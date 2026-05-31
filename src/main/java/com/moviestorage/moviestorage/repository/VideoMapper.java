package com.moviestorage.moviestorage.repository;

import com.moviestorage.moviestorage.vo.VideoVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 영상 조회용 MyBatis 매퍼를 제공한다.
 */
@Mapper
public interface VideoMapper {

    /**
     * 전체 영상 목록을 조회한다.
     *
     * @return 영상 목록
     */
    List<VideoVO> selectAllVideos();

    /**
     * 검색 조건에 맞는 영상 목록을 조회한다.
     *
     * @return 영상 목록
     */
    List<VideoVO> selectVideos();
}
