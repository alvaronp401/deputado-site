package com.deputado.site.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // desativa CSRF (sem formulários dinâmicos por enquanto)
            .authorizeHttpRequests(auth -> auth
                // 🔹 libera acesso às rotas públicas e arquivos estáticos
                .requestMatchers(
                    "/", 
                    "/qr", 
                    "/css/**", 
                    "/js/**", 
                    "/img/**", 
                    "/favicon.ico" // ✅ libera o favicon
                ).permitAll()
                .anyRequest().authenticated()
            )
            .headers(headers -> headers
                .frameOptions(frame -> frame.sameOrigin())
                .contentTypeOptions(content -> content.disable())
                .cacheControl(cache -> cache.disable())
            );

        return http.build();
    }
}
