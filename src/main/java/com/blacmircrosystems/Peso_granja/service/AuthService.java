package com.blacmircrosystems.Peso_granja.service;

import com.blacmircrosystems.Peso_granja.dto.request.LoginRequest;
import com.blacmircrosystems.Peso_granja.dto.response.LoginResponse;
import com.blacmircrosystems.Peso_granja.entity.UserAccount;
import com.blacmircrosystems.Peso_granja.repository.UserAccountRepository;
import com.blacmircrosystems.Peso_granja.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.CredentialsExpiredException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor

public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserAccountRepository userAccountRepository;

    public Authentication authenticate(LoginRequest request) {

        Authentication credentials =
                UsernamePasswordAuthenticationToken.unauthenticated(
                        request.getUsername(),
                        request.getPassword()
                );

        return authenticationManager.authenticate(credentials);
    }

    public LoginResponse login(LoginRequest request) {

        // 1. Autenticar al usuario
        Authentication authentication = authenticate(request);

        // 2. Consultar su cuenta
        UserAccount userAccount = userAccountRepository
                .findByUsername(authentication.getName())
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "Usuario no encontrado"
                        )
                );

        // 3. Comprobar si necesita cambiar su contraseña
        if (Boolean.TRUE.equals(
                userAccount.getMustChangePassword())) {

            LocalDateTime expiresAt =
                    userAccount.getTemporaryPasswordExpiresAt();

            if (expiresAt == null ||
                    !expiresAt.isAfter(LocalDateTime.now())) {

                throw new CredentialsExpiredException(
                        "La contraseña temporal ha expirado"
                );
            }

            // JWT especial para cambiar la contraseña
            String temporaryToken =
                    jwtService.generatePasswordChangeToken(
                            authentication
                    );

            return new LoginResponse(
                    temporaryToken,
                    "Bearer",
                    "PASSWORD_CHANGE"
            );
        }

        // 4. Login normal
        String accessToken =
                jwtService.generateToken(authentication);

        String role = authentication.getAuthorities().stream()
                .map(authority -> authority.getAuthority())
                .filter(authority -> authority.startsWith("ROLE_"))
                .map(authority ->
                        authority.substring("ROLE_".length())
                )
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException(
                                "La cuenta no tiene un rol asignado"
                        )
                );

        return new LoginResponse(
                accessToken,
                "Bearer",
                role
        );
    }
}
