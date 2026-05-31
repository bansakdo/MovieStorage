package com.moviestorage.moviestorage.type;

import lombok.Getter;

/**
 * 다국어 메시지의 분류 유형을 정의한다.
 */
@Getter
public enum MessageType {
    LABEL("LABEL"),             // UI 라벨 (버튼, 메뉴, 필드명 등)
    INFO("INFO"),               // 안내 메시지
    WARNING("WARNING"),         // 경고 메시지
    ERROR("ERROR"),             // 오류 메시지
    CONFIRM("CONFIRM"),         // 확인/컨펌 다이얼로그 메시지
    VALIDATION("VALIDATION"),   // 입력값 검증 메시지
    TOAST("TOAST"),             // 토스트 알림 메시지
    SYSTEM("SYSTEM");           // 시스템 메시지 (서버 내부, 로그 등)

    private final String type;

    /**
     * 메시지 타입 문자열을 사용해 enum 값을 생성한다.
     *
     * @param type 메시지 타입 문자열
     */
    MessageType(String type) {
        this.type = type;
    }
}
