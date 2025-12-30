package com.event_platform.test.config;

import com.event_platform.test.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final UserService userService;

    public SecurityConfig(UserService userService) {
        this.userService = userService;
    }


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // Отключаем CSRF
                .csrf(csrf -> csrf.disable())

                // Настраиваем авторизацию
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/VAADIN/**",
                                "/frontend/**",
                                "/webjars/**",
                                "/login",
                                "/users/register"
                        ).permitAll()
                        .anyRequest().authenticated()
                )

                // Включаем Basic Auth
                .httpBasic(Customizer.withDefaults()); // <- вот здесь Customizer.withDefaults()

        return http.build();
    }

    @Bean
    public AuthenticationManager authManager(HttpSecurity http, PasswordEncoder passwordEncoder) throws Exception {
        AuthenticationManagerBuilder authBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
        authBuilder
                .userDetailsService(userService)  // userService должен реализовывать UserDetailsService
                .passwordEncoder(passwordEncoder);
        return authBuilder.build(); // больше не нужен and()
    }


}