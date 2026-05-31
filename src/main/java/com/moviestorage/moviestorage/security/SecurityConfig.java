package com.moviestorage.moviestorage.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.moviestorage.moviestorage.service.MessageService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.lang.NonNull;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 스프링 시큐리티 인증/인가 및 JSON 로그인 응답을 구성한다.
 */
@Configuration
@EnableWebSecurity
@Slf4j
public class SecurityConfig {

    private final UserDetailsService userDetailsService;
    private final ObjectMapper objectMapper;
    private final MessageService messageService;

    /**
     * 보안 설정 객체를 생성한다.
     *
     * @param userDetailsService DB 사용자 인증 서비스
     * @param objectMapper JSON 직렬화 도구
     * @param messageService 다국어 메시지 서비스
     */
    public SecurityConfig(
            UserDetailsService userDetailsService,
            ObjectMapper objectMapper,
            MessageService messageService
    ) {
        this.userDetailsService = userDetailsService;
        this.objectMapper = objectMapper;
        this.messageService = messageService;
    }

    /**
     * 요청의 Accept-Language 헤더에서 locale을 추출한다.
     *
     * @param request HTTP 요청
     * @return 언어 코드, 없으면 ko
     */
    private String resolveLocale(HttpServletRequest request) {
        String acceptLanguage = request.getHeader("Accept-Language");
        if (acceptLanguage != null && !acceptLanguage.isBlank()) {
            String primary = acceptLanguage.split("[,;]")[0].trim();
            if (primary.contains("-")) {
                primary = primary.split("-")[0];
            }
            return primary.toLowerCase();
        }
        return "ko";
    }

    /**
     * 인증 객체에서 첫 번째 ROLE_* 권한을 접두사 없이 반환한다.
     *
     * @param authentication 인증 객체
     * @return 사용자 역할 문자열, 없으면 USER
     */
    private String extractRole(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(authority -> authority.startsWith("ROLE_"))
                .map(authority -> authority.substring(5))
                .findFirst()
                .orElse("USER");
    }

    /**
     * 프론트엔드 개발 서버와의 CORS 허용 정책을 생성한다.
     *
     * @return CORS 설정 소스
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:5173"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    /**
     * 애플리케이션의 인증/인가 및 로그인/로그아웃 JSON 응답을 구성한다.
     *
     * @param http HttpSecurity 객체
     * @return SecurityFilterChain
     * @throws Exception 시큐리티 설정 실패
     */
    @Bean
    public SecurityFilterChain filterChain(final @NonNull HttpSecurity http) throws Exception {
        return http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth ->
                        auth
                                .requestMatchers("/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**").permitAll()
                                .requestMatchers("/api/users/**").hasRole("ADMIN")
                                .requestMatchers("/api/auth/**").permitAll()
                                .requestMatchers("/api/**").permitAll()
                                .anyRequest().permitAll()
                )
                .formLogin(login ->
                        login
                                .loginProcessingUrl("/api/auth/login")
                                .usernameParameter("username")
                                .passwordParameter("password")
                                .successHandler((request, response, authentication) -> {
                                    log.debug("login success! {}", authentication.getName());
                                    response.setStatus(HttpStatus.OK.value());
                                    response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                                    response.setCharacterEncoding("UTF-8");
                                    Map<String, Object> body = new HashMap<>();
                                    body.put("success", true);
                                    body.put("username", authentication.getName());
                                    body.put("role", extractRole(authentication));
                                    objectMapper.writeValue(response.getWriter(), body);
                                })
                                .failureHandler((request, response, exception) -> {
                                    log.debug("login failed: {}", exception.getMessage());
                                    String locale = resolveLocale(request);
                                    response.setStatus(HttpStatus.UNAUTHORIZED.value());
                                    response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                                    response.setCharacterEncoding("UTF-8");
                                    Map<String, Object> body = new HashMap<>();
                                    body.put("success", false);
                                    body.put("message", messageService.getMessage("error.login.failed", locale));
                                    objectMapper.writeValue(response.getWriter(), body);
                                })
                                .permitAll()
                )
                .logout(logout ->
                        logout
                                .logoutUrl("/api/auth/logout")
                                .addLogoutHandler((request, response, authentication) -> {
                                    HttpSession session = request.getSession(false);
                                    if (session != null) {
                                        session.invalidate();
                                    }
                                })
                                .logoutSuccessHandler((request, response, authentication) -> {
                                    response.setStatus(HttpStatus.OK.value());
                                    response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                                    response.setCharacterEncoding("UTF-8");
                                    Map<String, Object> body = new HashMap<>();
                                    body.put("success", true);
                                    objectMapper.writeValue(response.getWriter(), body);
                                })
                                .deleteCookies("remember-me", "JSESSIONID")
                )
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((request, response, authException) -> {
                            String locale = resolveLocale(request);
                            response.setStatus(HttpStatus.UNAUTHORIZED.value());
                            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                            response.setCharacterEncoding("UTF-8");
                            Map<String, Object> body = new HashMap<>();
                            body.put("success", false);
                            body.put("message", messageService.getMessage("error.auth.required", locale));
                            objectMapper.writeValue(response.getWriter(), body);
                        })
                )
                .rememberMe(rememberMe ->
                        rememberMe
                                .rememberMeParameter("remember")
                                .tokenValiditySeconds(3600)
                                .userDetailsService(userDetailsService)
                )
                .build();
    }

    /**
     * SHA-256 비밀번호 인코더를 빈으로 등록한다.
     *
     * @return PasswordEncoder 구현체
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new Sha256PasswordEncoder();
    }
}
