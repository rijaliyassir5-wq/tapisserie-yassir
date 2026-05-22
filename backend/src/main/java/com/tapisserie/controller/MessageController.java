package com.tapisserie.controller;

import com.tapisserie.dto.ConversationDto;
import com.tapisserie.dto.MessageDto;
import com.tapisserie.dto.SendMessageRequest;
import com.tapisserie.security.AppUserDetails;
import com.tapisserie.service.MessageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
@Tag(name = "Messagerie")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    @Operation(summary = "Envoyer un message")
    public ResponseEntity<MessageDto> send(@AuthenticationPrincipal AppUserDetails principal,
                                           @Valid @RequestBody SendMessageRequest req) {
        return ResponseEntity.ok(messageService.send(principal.getId(), req));
    }

    @GetMapping
    @Operation(summary = "Récupérer la conversation avec un autre utilisateur")
    public ResponseEntity<List<MessageDto>> conversation(@AuthenticationPrincipal AppUserDetails principal,
                                                         @RequestParam("withUserId") Long withUserId) {
        return ResponseEntity.ok(messageService.conversation(principal.getId(), withUserId));
    }

    @GetMapping("/conversations")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Lister les conversations (admin)")
    public ResponseEntity<List<ConversationDto>> conversations(@AuthenticationPrincipal AppUserDetails principal) {
        return ResponseEntity.ok(messageService.conversationsFor(principal.getId()));
    }
}
