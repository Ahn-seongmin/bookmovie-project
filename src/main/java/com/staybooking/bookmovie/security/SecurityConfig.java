package com.staybooking.bookmovie.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())   // 학습용: API 테스트를 쉽게 하려고 끔
                .authorizeHttpRequests(auth -> auth
                        // 화면 파일은 누구나 열 수 있음 (데이터는 API가 막음)
                        .requestMatchers("/", "/index.html", "/login.html", "/recommend.html",
                                "/admin.html", "/style.css", "/i18n.js", "/i18n-extra.js",
                                "/i18n-admin.js", "/nav.js",
                                "/favicon.ico", "/health", "/error").permitAll()
                        .requestMatchers(HttpMethod.POST, "/members").permitAll()
                        // 관리자 전용: 모든 회원과 모든 기록 조회
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        // 추천 작품: 담기는 모든 로그인 사용자, 등록/수정/삭제는 관리자만
                        .requestMatchers(HttpMethod.POST, "/recommendations/*/wish").authenticated()
                        .requestMatchers(HttpMethod.POST, "/recommendations").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/recommendations/*").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/recommendations/*").hasRole("ADMIN")
                        .anyRequest().authenticated())
                .formLogin(form -> form
                        .loginProcessingUrl("/login")
                        .usernameParameter("email")
                        .passwordParameter("password")
                        .successHandler((req, res, auth) -> res.setStatus(HttpStatus.OK.value()))
                        .failureHandler((req, res, ex) -> res.setStatus(HttpStatus.UNAUTHORIZED.value())))
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessHandler((req, res, auth) -> res.setStatus(HttpStatus.OK.value())))
                .exceptionHandling(e -> e
                        .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)));
        return http.build();
    }
}