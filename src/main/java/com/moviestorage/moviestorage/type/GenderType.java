package com.moviestorage.moviestorage.type;

import lombok.Getter;

/**
 * 사용자 및 배우의 성별 코드를 정의한다.
 */
@Getter
public enum GenderType {
    M("MALE"),
    F("FEMALE"),
    N("NON_BINARY");

    private final String gender;

    /**
     * 성별 문자열을 사용해 enum 값을 생성한다.
     *
     * @param gender 성별 문자열
     */
    GenderType(String gender) {
        this.gender = gender;
    }
}
