package com.moviestorage.moviestorage.vo;

import com.moviestorage.moviestorage.type.MessageType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Comment;

/**
 * 다국어 메시지 정보를 저장하는 엔티티다.
 */
@Entity(name = "messages")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(uniqueConstraints = {
        @UniqueConstraint(name = "uk_message_code_locale", columnNames = {"code", "locale"})
})
public class MessageVO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Comment("메시지 코드 (예: error.login.failed)")
    @Column(name = "code", nullable = false, length = 100)
    private String code;

    @Comment("언어 코드 (예: ko, en, ja)")
    @Column(name = "locale", nullable = false, length = 10)
    private String locale;

    @Comment("메시지 종류")
    @Column(nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private MessageType messageType;

    @Comment("메시지 본문")
    @Column(nullable = false, columnDefinition = "TEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci")
    private String content;

    @Comment("메시지 설명 (관리용)")
    @Column(length = 200)
    private String description;
}
