package com.moviestorage.moviestorage.type;

/**
 * 영상 콘텐츠의 미디어 유형을 정의한다.
 */
public enum MediaType {
    TV("TV"),
    MOVIE("MOVIE");

    private final String videoType;

    /**
     * 미디어 타입 문자열로 enum 값을 생성한다.
     *
     * @param videoType 미디어 타입 문자열
     */
    MediaType(String videoType) {
        this.videoType = videoType;
    }

    /**
     * 미디어 타입 문자열 값을 반환한다.
     *
     * @return 미디어 타입 문자열
     */
    public String getVideoType() {
        return videoType;
    }
}
