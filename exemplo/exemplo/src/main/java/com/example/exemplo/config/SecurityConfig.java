package com.example.exemplo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // 1. As regras: quem pode acessar o quê
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // API REST não usa CSRF (é coisa de formulário de site)
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // pede login em toda requisição
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/status", "/error").permitAll() // públicas
                        .anyRequest().authenticated()                     // todo o resto exige login
                )
                .httpBasic(Customizer.withDefaults()); // usa autenticação HTTP Basic
        return http.build();
    }

    // 2. Como as senhas são codificadas (o enunciado pede "mecanismo apropriado")
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // 3. O usuário pedido no enunciado
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        UserDetails avaliador = User.withUsername("avaliador")
                .password(encoder.encode("senai123")) // a senha é guardada codificada, nunca em texto puro
                .roles("USER")
                .build();
        return new InMemoryUserDetailsManager(avaliador);
    }
}