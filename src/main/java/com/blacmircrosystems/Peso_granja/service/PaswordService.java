package com.blacmircrosystems.Peso_granja.service;


import com.blacmircrosystems.Peso_granja.dto.request.ChangeTemporaryPasswordRequest;
import com.blacmircrosystems.Peso_granja.entity.UserAccount;
import com.blacmircrosystems.Peso_granja.repository.UserAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PaswordService {

    private final UserAccountRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void changeTemporaryPassword(
            String username,
            ChangeTemporaryPasswordRequest request
    ) {

        UserAccount user = repository
                .findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Usuario no encontrado"
                        )
                );

        if (!user.getMustChangePassword()) {
            throw new RuntimeException(
                    "La cuenta no requiere cambio de contraseña"
            );
        }

        if (!request.newPassword()
                .equals(request.confirmPassword())) {

            throw new RuntimeException(
                    "Las contraseñas no coinciden"
            );
        }

        if (request.newPassword().length() < 12) {
            throw new RuntimeException(
                    "La contraseña debe tener al menos 12 caracteres"
            );
        }

        if (passwordEncoder.matches(
                request.newPassword(),
                user.getPasswordHash()
        )) {
            throw new RuntimeException(
                    "Debes utilizar una contraseña diferente"
            );
        }

        // Guardar nueva contraseña
        user.setPasswordHash(
                passwordEncoder.encode(
                        request.newPassword()
                )
        );

        // Ya no requiere cambiar contraseña
        user.setMustChangePassword(false);

        // Eliminar la fecha de expiración
        user.setTemporaryPasswordExpiresAt(null);
    }
}

