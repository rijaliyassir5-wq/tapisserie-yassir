package com.tapisserie.service;

import com.tapisserie.dto.ConversationDto;
import com.tapisserie.dto.MessageDto;
import com.tapisserie.dto.SendMessageRequest;
import com.tapisserie.exception.BadRequestException;
import com.tapisserie.model.Message;
import com.tapisserie.model.User;
import com.tapisserie.repository.MessageRepository;
import com.tapisserie.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;

    public MessageService(MessageRepository messageRepository, UserRepository userRepository) {
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
    }

    public MessageDto send(Long senderId, SendMessageRequest req) {
        if ((req.content() == null || req.content().isBlank()) && (req.image() == null || req.image().isBlank())) {
            throw new BadRequestException("Le message doit contenir du texte ou une image");
        }
        Message message = Message.builder()
                .senderId(senderId)
                .receiverId(req.receiverId())
                .content(req.content())
                .image(req.image())
                .build();
        return MessageDto.from(messageRepository.save(message));
    }

    public List<MessageDto> conversation(Long userA, Long userB) {
        return messageRepository.findConversation(userA, userB).stream()
                .map(MessageDto::from)
                .toList();
    }

    /** Admin view: every client the support has talked to (or who wrote in), with last message. */
    public List<ConversationDto> conversationsFor(Long userId) {
        List<Long> partnerIds = messageRepository.findConversationPartnerIds(userId);
        List<ConversationDto> result = new ArrayList<>();
        for (Long partnerId : partnerIds) {
            List<Message> conv = messageRepository.findConversation(userId, partnerId);
            if (conv.isEmpty()) continue;
            Message last = conv.get(conv.size() - 1);
            User partner = userRepository.findById(partnerId).orElse(null);
            if (partner == null) continue;
            String preview = last.getContent() != null && !last.getContent().isBlank()
                    ? last.getContent() : "[image]";
            result.add(new ConversationDto(partner.getId(), partner.getFullname(),
                    partner.getEmail(), preview, last.getCreatedAt()));
        }
        result.sort((a, b) -> b.lastMessageAt().compareTo(a.lastMessageAt()));
        return result;
    }
}
