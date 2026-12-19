package com.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.app.security.JwtAuthenticationFilter;

import java.util.Arrays;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            // =========================
            // CORS
            // =========================
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))

            // =========================
            // CSRF
            // =========================
            .csrf(csrf -> csrf.disable())

            // =========================
            // SESSION
            // =========================
            .sessionManagement(session ->
                session.sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS
                )
            )

            // =========================
            // AUTHORIZATION
            // =========================
            .authorizeHttpRequests(auth -> auth

                // OPTIONS request - important for CORS
                .requestMatchers(
                    org.springframework.http.HttpMethod.OPTIONS,
                    "/**"
                ).permitAll()

                // Admin
                .requestMatchers("/admin/**").permitAll()

                // Authentication
                .requestMatchers("/auth/**").permitAll()

                // User
                .requestMatchers("/user/**").permitAll()

                // Owner
                .requestMatchers("/owner/**").permitAll()

                // PG
                .requestMatchers("/pg/**").permitAll()

                // Room
                .requestMatchers("/room/**").permitAll()

                // Booking
                .requestMatchers("/booking/**").permitAll()

                // Payment
                .requestMatchers("/payment/**").permitAll()

                // Review
                .requestMatchers("/review/**").permitAll()

                // Document
                .requestMatchers("/document/**").permitAll()

                // PG Document
                .requestMatchers("/pg-document/**").permitAll()

                // PG Image
                .requestMatchers("/pg-image/**").permitAll()

                // Amenity
                .requestMatchers("/amenity/**").permitAll()

                // Wishlist
                .requestMatchers("/wishlist/**").permitAll()

                // File
                .requestMatchers("/file/**").permitAll()

                // Email
                .requestMatchers("/email/**").permitAll()

                // Image
                .requestMatchers("/image/**").permitAll()

                // Dashboard
                .requestMatchers("/dashboard/**").permitAll()

                // Profile
                .requestMatchers("/profile/**").permitAll()
                
                .requestMatchers("/uploads/**").permitAll()

                // Swagger
                .requestMatchers("/v3/api-docs/**").permitAll()
                .requestMatchers("/swagger-ui/**").permitAll()
                .requestMatchers("/swagger-ui.html").permitAll()

                // Hello
                .requestMatchers("/hello").permitAll()
                
                .requestMatchers("/room-image/**").permitAll()

                // Error
                .requestMatchers("/error").permitAll()

                .anyRequest().authenticated()
            )

            // =========================
            // JWT FILTER
            // =========================
            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }

    // =====================================================
    // CORS CONFIGURATION
    // =====================================================

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(
            Arrays.asList(
                "http://localhost:5173"
            )
        );

        configuration.setAllowedMethods(
            Arrays.asList(
                "GET",
                "POST",
                "PUT",
                "DELETE",
                "PATCH",
                "OPTIONS"
            )
        );

        configuration.setAllowedHeaders(
            Arrays.asList(
                "Authorization",
                "Content-Type",
                "Accept",
                "Origin",
                "X-Requested-With"
            )
        );

        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration(
            "/**",
            configuration
        );

        return source;
    }

    // =====================================================
    // AUTHENTICATION MANAGER
    // =====================================================

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration)
            throws Exception {

        return configuration.getAuthenticationManager();
    }
}