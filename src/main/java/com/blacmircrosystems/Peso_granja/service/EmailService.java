package com.blacmircrosystems.Peso_granja.service;


import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String sender;

    public void sendCredentials(
            String email,
            String username,
            String password
    ) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setFrom(sender);
        message.setTo(email);

        message.setSubject(
                "Credenciales de acceso - Piyosoft"
        );

        message.setText(
                "Bienvenido a Piyosoft.\n\n" +
                        "Se ha creado una cuenta para ti.\n\n" +
                        "Tus credenciales son:\n\n" +
                        "Usuario: " + username + "\n" +
                        "Contraseña: " + password + "\n\n" +
                        "Por seguridad, cambia tu contraseña " +
                        "después de iniciar sesión.\n\n" +
                        "Equipo Piyosoft"
        );

        mailSender.send(message);
    }
}
