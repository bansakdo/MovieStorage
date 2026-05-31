package com.moviestorage.moviestorage.controller;

import com.moviestorage.moviestorage.service.MessageService;
import com.moviestorage.moviestorage.type.MessageType;
import com.moviestorage.moviestorage.vo.MessageVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 다국어 메시지 조회 및 관리 API를 제공한다.
 */
@RestController
@RequestMapping("/api/messages")
@Tag(name = "Messages", description = "다국어 메시지 관리 API")
public class MessageController {

    private final MessageService messageService;

    /**
     * 메시지 컨트롤러를 생성한다.
     *
     * @param messageService 메시지 서비스
     */
    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    /**
     * 특정 언어의 전체 메시지를 code-content 맵으로 조회한다.
     *
     * @param locale 언어 코드
     * @return 메시지 맵 응답
     */
    @GetMapping
    @Operation(summary = "전체 메시지 조회", description = "특정 언어의 전체 메시지를 key-value 맵으로 조회한다.")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "메시지 조회 성공")})
    public ResponseEntity<Map<String, String>> getAllMessages(@RequestParam(defaultValue = "ko") String locale) {
        List<MessageVO> messages = messageService.getAllMessages(locale);
        Map<String, String> map = messages.stream()
                .collect(Collectors.toMap(MessageVO::getCode, MessageVO::getContent));
        return ResponseEntity.ok(map);
    }

    /**
     * 특정 코드와 언어의 메시지를 조회한다.
     *
     * @param code 메시지 코드
     * @param locale 언어 코드
     * @return 메시지 상세 응답
     */
    @GetMapping("/code/{code:.+}")
    @Operation(summary = "단일 메시지 조회", description = "메시지 코드와 언어로 단일 메시지를 조회한다.")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "메시지 조회 성공")})
    public ResponseEntity<Map<String, String>> getMessage(
            @PathVariable String code,
            @RequestParam(defaultValue = "ko") String locale
    ) {
        String content = messageService.getMessage(code, locale);
        return ResponseEntity.ok(Map.of("code", code, "locale", locale, "content", content));
    }

    /**
     * 특정 메시지 코드의 모든 언어 버전을 조회한다.
     *
     * @param code 메시지 코드
     * @return 모든 언어 메시지 목록 응답
     */
    @GetMapping("/code/{code:.+}/all")
    @Operation(summary = "메시지 전체 언어 조회", description = "하나의 메시지 코드에 대한 전체 언어 버전을 조회한다.")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "메시지 조회 성공")})
    public ResponseEntity<List<MessageVO>> getMessageAllLocales(@PathVariable String code) {
        return ResponseEntity.ok(messageService.getMessageAllLocales(code));
    }

    /**
     * 메시지 타입과 언어로 메시지 목록을 조회한다.
     *
     * @param messageType 메시지 타입
     * @param locale 언어 코드
     * @return 타입별 메시지 목록 응답
     */
    @GetMapping("/type/{messageType}")
    @Operation(summary = "타입별 메시지 조회", description = "메시지 타입과 언어로 메시지 목록을 조회한다.")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "메시지 조회 성공")})
    public ResponseEntity<List<MessageVO>> getMessagesByType(
            @PathVariable MessageType messageType,
            @RequestParam(defaultValue = "ko") String locale
    ) {
        return ResponseEntity.ok(messageService.getMessagesByType(messageType, locale));
    }

    /**
     * 메시지를 저장한다.
     *
     * @param message 저장할 메시지 엔티티
     * @return 저장된 메시지 응답
     */
    @PostMapping
    @Operation(summary = "메시지 저장", description = "메시지를 신규 생성하거나 수정한다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "메시지 저장 성공"),
            @ApiResponse(responseCode = "401", description = "인증 필요")
    })
    @SecurityRequirement(name = "cookieAuth")
    public ResponseEntity<MessageVO> saveMessage(@RequestBody MessageVO message) {
        return ResponseEntity.ok(messageService.saveMessage(message));
    }

    /**
     * 메시지를 삭제한다.
     *
     * @param id 메시지 식별자
     * @return 빈 응답
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "메시지 삭제", description = "메시지 식별자로 메시지를 삭제한다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "메시지 삭제 성공"),
            @ApiResponse(responseCode = "401", description = "인증 필요")
    })
    @SecurityRequirement(name = "cookieAuth")
    public ResponseEntity<Void> deleteMessage(@PathVariable long id) {
        messageService.deleteMessage(id);
        return ResponseEntity.ok().build();
    }
}
