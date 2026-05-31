package com.moviestorage.moviestorage.vo;

import lombok.Getter;
import lombok.Setter;

/**
 * 통합 검색 결과를 표현하는 DTO다.
 */
@Getter
@Setter
public class SearchAllVO {

    private ActorVO actorVO;
    private VideoVO videoVO;
}
