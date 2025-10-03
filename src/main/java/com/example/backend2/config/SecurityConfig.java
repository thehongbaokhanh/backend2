package com.example.backend2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable()) // tắt CSRF cho API
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/capitals", "/api/capitals/*").permitAll() // GET không cần login
                        .anyRequest().authenticated() // còn lại phải login
                )
                .httpBasic(Customizer.withDefaults()); // dùng Basic Auth

        return http.build();
    }
}
