package com.tapisserie.service;

import com.tapisserie.dto.AiSuggestRequest;
import com.tapisserie.dto.AiSuggestResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

/**
 * Lightweight AI decoration assistant.
 * Sends a short prompt to the OpenAI Chat Completions API and returns plain text advice.
 * If no API key is configured, falls back to a deterministic local suggestion so the
 * feature still works during a demo.
 */
@Service
public class AiService {

    private static final Logger log = LoggerFactory.getLogger(AiService.class);
    private static final String OPENAI_URL = "https://api.openai.com/v1/chat/completions";

    private final String apiKey;
    private final String model;
    private final RestTemplate restTemplate = new RestTemplate();

    public AiService(@Value("${app.openai.api-key:}") String apiKey,
                     @Value("${app.openai.model:gpt-4o-mini}") String model) {
        this.apiKey = apiKey;
        this.model = model;
    }

    public AiSuggestResponse suggest(AiSuggestRequest req) {
        List<String> colors = suggestColors(req);
        String prompt = buildPrompt(req);

        if (apiKey == null || apiKey.isBlank()) {
            log.info("OPENAI_API_KEY non configurée: utilisation de la suggestion locale.");
            return new AiSuggestResponse(localSuggestion(req), colors);
        }

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);

            Map<String, Object> payload = Map.of(
                    "model", model,
                    "messages", List.of(
                            Map.of("role", "system", "content",
                                    "Tu es un décorateur d'intérieur. Donne un conseil court (2-3 phrases) " +
                                    "en français sur le choix de tapisserie."),
                            Map.of("role", "user", "content", prompt)
                    ),
                    "max_tokens", 160,
                    "temperature", 0.7
            );

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(payload, headers);
            @SuppressWarnings("unchecked")
            Map<String, Object> response = restTemplate.postForObject(OPENAI_URL, entity, Map.class);

            String text = extractContent(response);
            if (text == null || text.isBlank()) {
                text = localSuggestion(req);
            }
            return new AiSuggestResponse(text.trim(), colors);
        } catch (Exception e) {
            log.warn("Appel OpenAI échoué ({}). Repli sur la suggestion locale.", e.getMessage());
            return new AiSuggestResponse(localSuggestion(req), colors);
        }
    }

    @SuppressWarnings("unchecked")
    private String extractContent(Map<String, Object> response) {
        if (response == null) return null;
        List<Map<String, Object>> choices = (List<Map<String, Object>>) response.get("choices");
        if (choices == null || choices.isEmpty()) return null;
        Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
        if (message == null) return null;
        return (String) message.get("content");
    }

    private String buildPrompt(AiSuggestRequest req) {
        StringBuilder sb = new StringBuilder();
        sb.append("Type de pièce: ").append(req.roomType()).append(". ");
        if (req.color() != null && !req.color().isBlank()) {
            sb.append("Couleur souhaitée: ").append(req.color()).append(". ");
        }
        if (req.width() != null && req.length() != null) {
            sb.append("Dimensions: ").append(req.width()).append("m x ").append(req.length()).append("m");
            if (req.height() != null) sb.append(" x ").append(req.height()).append("m de hauteur");
            sb.append(". ");
        }
        sb.append("Quelle tapisserie recommandes-tu (style, couleur, motif) ?");
        return sb.toString();
    }

    /** Deterministic suggestion used when the OpenAI API is unavailable. */
    private String localSuggestion(AiSuggestRequest req) {
        double area = (req.width() != null && req.length() != null) ? req.width() * req.length() : 0;
        boolean small = area > 0 && area < 12;
        String tone = small ? "claire (beige ou gris clair)" : "plus contrastée et chaleureuse";
        String sizeWord = small ? "de petite taille" : "spacieuse";
        return String.format(
                "Pour cette %s %s, une tapisserie %s est recommandée afin d'agrandir visuellement l'espace " +
                "et d'apporter de la luminosité. Privilégiez un motif discret et une matière facile d'entretien.",
                req.roomType(), sizeWord, tone);
    }

    private List<String> suggestColors(AiSuggestRequest req) {
        double area = (req.width() != null && req.length() != null) ? req.width() * req.length() : 0;
        if (area > 0 && area < 12) {
            return List.of("Beige", "Gris clair", "Blanc cassé");
        }
        return switch (req.roomType() == null ? "" : req.roomType().toLowerCase()) {
            case "salon" -> List.of("Taupe", "Bleu canard", "Terracotta");
            case "chambre" -> List.of("Beige", "Vert sauge", "Bleu pastel");
            case "cuisine" -> List.of("Blanc", "Jaune doux", "Gris perle");
            case "bureau" -> List.of("Gris", "Bleu nuit", "Vert kaki");
            default -> List.of("Beige", "Gris clair", "Bleu pastel");
        };
    }
}
