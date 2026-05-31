package com.moviestorage.moviestorage.service;

import com.moviestorage.moviestorage.repository.MessageRepository;
import com.moviestorage.moviestorage.type.MessageType;
import com.moviestorage.moviestorage.vo.MessageVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * 다국어 메시지 조회와 저장을 담당한다.
 */
@Service
@Slf4j
public class MessageService {

    private static final String DEFAULT_LOCALE = "ko";
    private final MessageRepository messageRepository;

    /**
     * 메시지 서비스를 생성한다.
     *
     * @param messageRepository 메시지 저장소
     */
    @Autowired
    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    /**
     * 메시지 코드와 언어로 메시지 내용을 조회한다.
     * 해당 언어의 메시지가 없으면 기본 언어(ko)로 fallback,
     * 그마저도 없으면 메시지 코드를 그대로 반환한다.
     *
     * @param code 메시지 코드
     * @param locale 언어 코드
     * @return 메시지 본문
     */
    public String getMessage(String code, String locale) {
        // 1. 요청 언어로 조회
        Optional<MessageVO> message = messageRepository.findByCodeAndLocale(code, locale);
        if (message.isPresent()) {
            return message.get().getContent();
        }

        // 2. 기본 언어(ko)로 fallback
        if (!DEFAULT_LOCALE.equals(locale)) {
            Optional<MessageVO> fallback = messageRepository.findByCodeAndLocale(code, DEFAULT_LOCALE);
            if (fallback.isPresent()) {
                log.debug("메시지 locale fallback: code={}, 요청={}, fallback={}", code, locale, DEFAULT_LOCALE);
                return fallback.get().getContent();
            }
        }

        // 3. DB에 없으면 코드 자체를 반환
        log.warn("DB에 메시지가 존재하지 않습니다: code={}, locale={}", code, locale);
        return code;
    }

    /**
     * 기본 언어(ko) 기준으로 메시지를 조회한다.
     *
     * @param code 메시지 코드
     * @return 메시지 본문
     */
    public String getMessage(String code) {
        return getMessage(code, DEFAULT_LOCALE);
    }

    /**
     * 하나의 메시지 코드에 대한 모든 언어 메시지를 조회한다.
     *
     * @param code 메시지 코드
     * @return 언어별 메시지 목록
     */
    public List<MessageVO> getMessageAllLocales(String code) {
        return messageRepository.findByCode(code);
    }

    /**
     * 메시지 타입과 언어 코드로 메시지 목록을 조회한다.
     *
     * @param messageType 메시지 타입
     * @param locale 언어 코드
     * @return 메시지 목록
     */
    public List<MessageVO> getMessagesByType(MessageType messageType, String locale) {
        return messageRepository.findByMessageTypeAndLocale(messageType, locale);
    }

    /**
     * 특정 언어의 전체 메시지를 조회한다.
     *
     * @param locale 언어 코드
     * @return 메시지 목록
     */
    public List<MessageVO> getAllMessages(String locale) {
        return messageRepository.findByLocale(locale);
    }

    /**
     * 전체 언어의 메시지를 모두 조회한다.
     *
     * @return 전체 메시지 목록
     */
    public List<MessageVO> getAllMessages() {
        return messageRepository.findAll();
    }

    /**
     * 메시지를 저장한다.
     *
     * @param message 저장할 메시지
     * @return 저장된 메시지
     */
    public MessageVO saveMessage(MessageVO message) {
        return messageRepository.save(message);
    }

    /**
     * 식별자로 메시지를 삭제한다.
     *
     * @param id 메시지 식별자
     */
    public void deleteMessage(long id) {
        messageRepository.deleteById(id);
    }
}
