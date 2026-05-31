package com.moviestorage.moviestorage.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 인증 상태 조회 API를 제공한다.
 */
@Slf4j
@RestController
@RequestMapping("/api/auth")
@Tag(name = "Auth", description = "인증 및 세션 API")
public class LoginController {

    /**
     * 현재 로그인한 사용자의 인증 상태를 조회한다.
     *
     * @return 인증 상태, 사용자명, 권한이 포함된 응답
     */
    @GetMapping("/me")
    @Operation(summary = "현재 로그인 사용자 조회", description = "현재 세션의 인증 상태와 사용자 역할을 반환한다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "인증 상태 조회 성공")
    })
    @SecurityRequirement(name = "cookieAuth")
    public ResponseEntity<Map<String, Object>> me() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Map<String, Object> body = new HashMap<>();

        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            body.put("authenticated", true);
            body.put("username", auth.getName());
            body.put("role", extractRole(auth));
            return ResponseEntity.ok(body);
        }

        body.put("authenticated", false);
        return ResponseEntity.ok(body);
    }

    /**
     * Authentication 객체에서 첫 번째 권한을 ROLE_ 접두사 없는 문자열로 변환한다.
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
}
