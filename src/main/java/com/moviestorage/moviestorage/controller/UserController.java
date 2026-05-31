package com.moviestorage.moviestorage.controller;

import com.moviestorage.moviestorage.service.UserService;
import com.moviestorage.moviestorage.vo.UserVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 사용자 관련 API를 제공한다.
 */
@Slf4j
@RestController
@RequestMapping("/api/users")
@Tag(name = "Users", description = "사용자 관리 API")
public class UserController {

    private final UserService userService;

    /**
     * 사용자 컨트롤러를 생성한다.
     *
     * @param userService 사용자 서비스
     */
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * 전체 사용자 목록을 조회한다.
     * 관리자만 접근할 수 있다.
     *
     * @return 사용자 목록 응답
     * @throws Exception 사용자 조회 중 예외
     */
    @GetMapping
    @Operation(summary = "사용자 목록 조회", description = "관리자 권한으로 전체 사용자 목록을 조회한다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "사용자 목록 조회 성공"),
            @ApiResponse(responseCode = "401", description = "인증 필요"),
            @ApiResponse(responseCode = "403", description = "관리자 권한 필요")
    })
    @SecurityRequirement(name = "cookieAuth")
    public ResponseEntity<List<UserVO>> getUsers() throws Exception {
        log.debug("getUsers");
        return ResponseEntity.ok(userService.getAllUsers());
    }
}
