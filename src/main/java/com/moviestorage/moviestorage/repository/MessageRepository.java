package com.moviestorage.moviestorage.repository;

import com.moviestorage.moviestorage.type.MessageType;
import com.moviestorage.moviestorage.vo.MessageVO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 다국어 메시지 엔티티에 대한 JPA 저장소를 제공한다.
 */
@Repository
public interface MessageRepository extends JpaRepository<MessageVO, Long> {

    /**
     * 메시지 코드와 언어 코드로 메시지를 조회한다.
     *
     * @param code 메시지 코드
     * @param locale 언어 코드
     * @return 메시지 Optional
     */
    Optional<MessageVO> findByCodeAndLocale(String code, String locale);

    /**
     * 하나의 메시지 코드에 대한 모든 언어 버전을 조회한다.
     *
     * @param code 메시지 코드
     * @return 메시지 목록
     */
    List<MessageVO> findByCode(String code);

    /**
     * 메시지 타입과 언어 코드로 메시지 목록을 조회한다.
     *
     * @param messageType 메시지 타입
     * @param locale 언어 코드
     * @return 메시지 목록
     */
    List<MessageVO> findByMessageTypeAndLocale(MessageType messageType, String locale);

    /**
     * 특정 언어의 전체 메시지를 조회한다.
     *
     * @param locale 언어 코드
     * @return 메시지 목록
     */
    List<MessageVO> findByLocale(String locale);

    /**
     * 메시지 코드와 언어 조합의 존재 여부를 확인한다.
     *
     * @param code 메시지 코드
     * @param locale 언어 코드
     * @return 존재 여부
     */
    boolean existsByCodeAndLocale(String code, String locale);
}
