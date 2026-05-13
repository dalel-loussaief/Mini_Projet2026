package com.project.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.http.HttpMethod;
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            // ✅ ACTIVER CORS
            .cors(cors -> {})

            .authorizeHttpRequests(auth -> auth
                // ✅ AUTORISER OPTIONS (très important)
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                // ✅ routes publiques
                .requestMatchers(
                    "/auth/**",
                    "/swagger-ui/**",
                    "/api/**",
                    "/v3/api-docs/**"
                ).permitAll()

                // 🔒 sécuriser le reste
                .anyRequest().authenticated()
            );

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}