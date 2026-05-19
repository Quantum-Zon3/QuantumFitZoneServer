package com.Quantum.QZMotorCenterAuth.config.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.config.http.SessionCreationPolicy;

@Configuration
public class SecurityConfig {

        @Autowired
        private JwtFilter jwtFilter;

        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
                return http
                                .csrf(csrf -> csrf.disable())

                                .cors(cors -> {
                                })

                                .sessionManagement(session -> session
                                                .sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                                .authorizeHttpRequests(auth -> auth
                                                .dispatcherTypeMatchers(jakarta.servlet.DispatcherType.ASYNC,
                                                                jakarta.servlet.DispatcherType.ERROR)
                                                .permitAll()
                                                .requestMatchers("/error").permitAll()
                                                // Swagger UI
                                                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**",
                                                                "/swagger-ui.html")
                                                .permitAll()
                                                // Auth endpoints públicos
                                                .requestMatchers("/QFZServer/login").permitAll()
                                                .requestMatchers("/QFZServer/logout").permitAll()
                                                .requestMatchers("/QFZServer/refresh-token").permitAll()
                                                // Registro público
                                                .requestMatchers(HttpMethod.POST, "/QFZServer/personas").permitAll()
                                                // Todo lo demás requiere JWT
                                                .anyRequest().authenticated())

                                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)

                                .build();
        }
}
