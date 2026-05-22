package com.tapisserie.controller;

import com.tapisserie.dto.AiSuggestRequest;
import com.tapisserie.dto.AiSuggestResponse;
import com.tapisserie.service.AiService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@Tag(name = "Assistant IA (OpenAI)")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/suggest")
    @Operation(summary = "Suggestion de décoration et couleurs via OpenAI")
    public ResponseEntity<AiSuggestResponse> suggest(@Valid @RequestBody AiSuggestRequest req) {
        return ResponseEntity.ok(aiService.suggest(req));
    }
}
