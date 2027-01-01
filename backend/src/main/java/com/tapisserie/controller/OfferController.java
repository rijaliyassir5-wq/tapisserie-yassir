package com.tapisserie.controller;

import com.tapisserie.dto.CreateOfferRequest;
import com.tapisserie.dto.OfferDto;
import com.tapisserie.dto.UpdateOfferStatusRequest;
import com.tapisserie.security.AppUserDetails;
import com.tapisserie.service.OfferService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/offers")
@Tag(name = "Offres")
public class OfferController {

    private final OfferService offerService;

    public OfferController(OfferService offerService) {
        this.offerService = offerService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Envoyer une proposition au client (admin)")
    public ResponseEntity<OfferDto> create(@Valid @RequestBody CreateOfferRequest req) {
        return ResponseEntity.ok(offerService.create(req));
    }

    @GetMapping
    @Operation(summary = "Lister les offres d'une demande, ou les offres du client connecté")
    public ResponseEntity<List<OfferDto>> list(@AuthenticationPrincipal AppUserDetails principal,
                                               @RequestParam(value = "requestId", required = false) Long requestId) {
        if (requestId != null) {
            return ResponseEntity.ok(offerService.listByRequest(requestId, principal));
        }
        return ResponseEntity.ok(offerService.listForClient(principal.getId()));
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Accepter ou refuser une offre (client) / mettre à jour (admin)")
    public ResponseEntity<OfferDto> updateStatus(@AuthenticationPrincipal AppUserDetails principal,
                                                @PathVariable Long id,
                                                @Valid @RequestBody UpdateOfferStatusRequest req) {
        return ResponseEntity.ok(offerService.updateStatus(id, req.status(), principal));
    }
}
