package com.blacmircrosystems.Peso_granja.controller;


import com.blacmircrosystems.Peso_granja.dto.request.ChangeTemporaryPasswordRequest;
import com.blacmircrosystems.Peso_granja.service.PaswordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.web.bind.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/password")
@RequiredArgsConstructor
public class PasswordController {

    private final PaswordService service;

    @PostMapping("/change-temporary")
    public ResponseEntity<String> changeTemporary(
            @AuthenticationPrincipal Jwt jwt,
            @RequestBody ChangeTemporaryPasswordRequest request
    ) {

        service.changeTemporaryPassword(
                jwt.getSubject(),
                request
        );

        return ResponseEntity.ok(
                "Contraseña actualizada correctamente"
        );
    }
}

