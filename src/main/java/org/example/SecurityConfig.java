package org.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 1. Отключаем CSRF (обязательно для REST API, иначе POST-запросы будут блокироваться)
                .csrf(AbstractHttpConfigurer::disable)

                // 2. Настраиваем правила доступа
                .authorizeHttpRequests(auth -> auth
                        // Разрешаем регистрацию и логин без авторизации
                        .requestMatchers(HttpMethod.POST, "/users/registration").permitAll()
                        .requestMatchers(HttpMethod.POST, "/users/login").permitAll()
                        .requestMatchers(HttpMethod.GET, "/users").permitAll()

                        // Все остальные запросы требуют авторизации
                        .anyRequest().permitAll()
                )

                // 3. Отключаем стандартную форму логина (для API она не нужна)
                .formLogin(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable);

        return http.build();
    }
}