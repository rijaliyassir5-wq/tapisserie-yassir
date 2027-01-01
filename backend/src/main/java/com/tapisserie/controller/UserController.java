package com.tapisserie.controller;

import com.tapisserie.dto.UpdateProfileRequest;
import com.tapisserie.dto.UserDto;
import com.tapisserie.exception.NotFoundException;
import com.tapisserie.security.AppUserDetails;
import com.tapisserie.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@Tag(name = "Utilisateurs")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    @Operation(summary = "Récupérer le profil courant")
    public ResponseEntity<UserDto> me(@AuthenticationPrincipal AppUserDetails principal) {
        return ResponseEntity.ok(UserDto.from(principal.getUser()));
    }

    @PutMapping("/me")
    @Operation(summary = "Modifier le profil (nom, téléphone, adresse)")
    public ResponseEntity<UserDto> updateMe(@AuthenticationPrincipal AppUserDetails principal,
                                            @Valid @RequestBody UpdateProfileRequest req) {
        return ResponseEntity.ok(userService.updateProfile(principal.getId(), req));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Lister les clients (admin)")
    public ResponseEntity<List<UserDto>> clients() {
        return ResponseEntity.ok(userService.listClients());
    }

    @GetMapping("/support")
    @Operation(summary = "Récupérer le contact support (admin) pour démarrer un chat")
    public ResponseEntity<UserDto> support() {
        return ResponseEntity.ok(userService.getSupport());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un utilisateur par id (soi-même, ou admin)")
    public ResponseEntity<UserDto> byId(@AuthenticationPrincipal AppUserDetails principal,
                                        @PathVariable Long id) {
        if (!principal.canAccessDataOf(id)) {
            throw new NotFoundException("Utilisateur introuvable");
        }
        return ResponseEntity.ok(UserDto.from(userService.getById(id)));
    }
}
