package com.moviestorage.moviestorage.security;

import org.springframework.security.crypto.password.PasswordEncoder;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * SHA-256 해시 기반 비밀번호 인코더를 제공한다.
 */
public class Sha256PasswordEncoder implements PasswordEncoder {

    /**
     * 원본 비밀번호를 SHA-256 해시 문자열로 변환한다.
     *
     * @param rawPassword 원본 비밀번호
     * @return 16진수 SHA-256 해시 문자열
     */
    @Override
    public String encode(CharSequence rawPassword) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(rawPassword.toString().getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(hash.length * 2);
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 알고리즘을 사용할 수 없습니다.", e);
        }
    }

    /**
     * 입력한 원본 비밀번호와 저장된 SHA-256 해시 문자열이 일치하는지 확인한다.
     *
     * @param rawPassword 원본 비밀번호
     * @param encodedPassword 저장된 해시 문자열
     * @return 일치 여부
     */
    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        return encode(rawPassword).equals(encodedPassword);
    }
}
