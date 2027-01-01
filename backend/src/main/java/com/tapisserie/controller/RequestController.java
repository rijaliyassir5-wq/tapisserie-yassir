package com.tapisserie.controller;

import com.tapisserie.dto.CreateRequestRequest;
import com.tapisserie.dto.RequestDto;
import com.tapisserie.dto.UpdateStatusRequest;
import com.tapisserie.security.AppUserDetails;
import com.tapisserie.service.RequestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
@Tag(name = "Demandes")
public class RequestController {

    private final RequestService requestService;

    public RequestController(RequestService requestService) {
        this.requestService = requestService;
    }

    @PostMapping
    @Operation(summary = "Créer une demande de tapisserie (client)")
    public ResponseEntity<RequestDto> create(@AuthenticationPrincipal AppUserDetails principal,
                                             @Valid @RequestBody CreateRequestRequest req) {
        return ResponseEntity.ok(requestService.create(principal.getId(), req));
    }

    @GetMapping
    @Operation(summary = "Lister les demandes (les siennes pour un client, toutes pour l'admin)")
    public ResponseEntity<List<RequestDto>> list(@AuthenticationPrincipal AppUserDetails principal) {
        return ResponseEntity.ok(requestService.listForUser(principal.getId(), principal.isAdmin()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Détail d'une demande")
    public ResponseEntity<RequestDto> get(@AuthenticationPrincipal AppUserDetails principal,
                                          @PathVariable Long id) {
        return ResponseEntity.ok(requestService.get(id, principal));
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Changer le statut d'une demande (admin)")
    public ResponseEntity<RequestDto> updateStatus(@PathVariable Long id,
                                                   @Valid @RequestBody UpdateStatusRequest req) {
        return ResponseEntity.ok(requestService.updateStatus(id, req.status()));
    }
}
