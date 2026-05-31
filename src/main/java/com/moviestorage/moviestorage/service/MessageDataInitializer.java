package com.moviestorage.moviestorage.service;

/**
 * 메시지 초기 데이터 주입은 더 이상 애플리케이션 시작 시 자동 실행하지 않는다.
 * 메시지 데이터는 DB에서 직접 관리한다.
 */
public final class MessageDataInitializer {

    /**
     * 유틸리티성 비활성 안내 클래스의 인스턴스 생성을 막는다.
     */
    private MessageDataInitializer() {
        // no-op
    }
}
