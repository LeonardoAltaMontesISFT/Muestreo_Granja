
package com.blacmircrosystems.Peso_granja.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;

import org.springframework.security.web.SecurityFilterChain;

import java.util.List;

@Configuration
public class SecurityConfig {

    @Bean
    public AuthenticationManager authenticationManager(
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder
    ) {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder);

        return new ProviderManager(provider);
    }

    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {

        JwtGrantedAuthoritiesConverter authoritiesConverter =
                new JwtGrantedAuthoritiesConverter();

        authoritiesConverter.setAuthoritiesClaimName("roles");
        authoritiesConverter.setAuthorityPrefix("");

        JwtAuthenticationConverter converter =
                new JwtAuthenticationConverter();

        converter.setJwtGrantedAuthoritiesConverter(jwt -> {

            String purpose = jwt.getClaimAsString("purpose");

            // Token exclusivo para cambio de contraseña
            if ("PASSWORD_CHANGE".equals(purpose)) {

                return List.of(
                        new SimpleGrantedAuthority(
                                "PASSWORD_CHANGE"
                        )
                );
            }

            // Rechazar propósitos desconocidos
            if (purpose != null && !"ACCESS".equals(purpose)) {
                return List.of();
            }

            // JWT normal: conservar permisos por rol
            return authoritiesConverter.convert(jwt);
        });

        return converter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtAuthenticationConverter jwtAuthenticationConverter
    ) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                .authorizeHttpRequests(auth -> auth

                        // LOGIN PÚBLICO
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/auth/login"
                        ).permitAll()

                        // CAMBIO OBLIGATORIO DE CONTRASEÑA
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/password/change-temporary"
                        ).hasAuthority("PASSWORD_CHANGE")

                        // ADMINISTRADOR
                        .requestMatchers(
                                "/api/admin/**"
                        ).hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/granja",
                                "/api/casetas",
                                "/api/encargado",
                                "/api/veterinario"
                        ).hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/granja/**",
                                "/api/casetas/**"
                        ).hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/granja/**",
                                "/api/casetas/**",
                                "/api/encargado/**",
                                "/api/veterinario/**"
                        ).hasRole("ADMIN")

                        // ENCARGADO
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/encargado/me"
                        ).hasRole("FARM_MANAGER")

                        // VETERINARIO
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/veterinario/me"
                        ).hasRole("VETERINARIAN")

                        // GRANJAS DEL ENCARGADO
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/granja/misgranjas/**"
                        ).hasRole("FARM_MANAGER")

                        // CASETAS
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/casetas/**"
                        ).hasAnyRole(
                                "ADMIN",
                                "FARM_MANAGER",
                                "VETERINARIAN"
                        )

                        // CONSULTAS DE PARVADAS Y REGISTROS
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/parvada/**",
                                "/api/parvadacaseta/**",
                                "/api/mortalidad/**",
                                "/api/muestreos",
                                "/api/muestreos/**",
                                "/api/consumo",
                                "/api/consumo/**",
                                "/api/muestreo",
                                "/api/muestreo/**"
                        ).hasAnyRole(
                                "FARM_MANAGER",
                                "VETERINARIAN"
                        )

                        // MODIFICACIONES DEL ENCARGADO
                        .requestMatchers(
                                "/api/parvada/**",
                                "/api/parvadacaseta/**",
                                "/api/mortalidad/**",
                                "/api/muestreos",
                                "/api/muestreos/**",
                                "/api/consumo",
                                "/api/consumo/**",
                                "/api/muestreo",
                                "/api/muestreo/**"
                        ).hasRole("FARM_MANAGER")

                        // ACTIVIDADES: CONSULTAR
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/actividades",
                                "/api/actividades/**"
                        ).hasAnyRole(
                                "FARM_MANAGER",
                                "VETERINARIAN"
                        )

                        // ACTIVIDADES: ACTUALIZAR
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/actividades",
                                "/api/actividades/**"
                        ).hasAnyRole(
                                "FARM_MANAGER",
                                "VETERINARIAN"
                        )

                        // ACTIVIDADES: OTRAS OPERACIONES
                        .requestMatchers(
                                "/api/actividades",
                                "/api/actividades/**"
                        ).hasRole("VETERINARIAN")

                        // CONSULTAR ENCARGADOS Y VETERINARIOS
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/encargado/**",
                                "/api/veterinario/**"
                        ).hasAnyRole(
                                "ADMIN",
                                "VETERINARIAN"
                        )

                        // TRATAMIENTOS: CONSULTAR
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/tratamientos",
                                "/api/tratamientos/**"
                        ).hasAnyRole(
                                "FARM_MANAGER",
                                "VETERINARIAN"
                        )

                        // TRATAMIENTOS: ACTUALIZAR
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/tratamientos",
                                "/api/tratamientos/**"
                        ).hasAnyRole(
                                "FARM_MANAGER",
                                "VETERINARIAN"
                        )

                        // REPORTES
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/reporte"
                        ).hasRole("FARM_MANAGER")

                        // TRATAMIENTOS: OTRAS OPERACIONES
                        .requestMatchers(
                                "/api/tratamientos",
                                "/api/tratamientos/**"
                        ).hasRole("VETERINARIAN")

                        // OTROS ENDPOINTS:
                        // exigir alguno de los roles del sistema
                        .anyRequest().hasAnyRole(
                                "ADMIN",
                                "FARM_MANAGER",
                                "VETERINARIAN"
                        )
                )

                .oauth2ResourceServer(oauth2 ->
                        oauth2.jwt(jwt ->
                                jwt.jwtAuthenticationConverter(
                                        jwtAuthenticationConverter
                                )
                        )
                )

                .httpBasic(basic -> basic.disable())

                .formLogin(form -> form.disable());

        return http.build();
    }
}
