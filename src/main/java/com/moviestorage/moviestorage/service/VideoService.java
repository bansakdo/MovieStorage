package com.moviestorage.moviestorage.service;


import com.moviestorage.moviestorage.repository.VideoRepository;
import com.moviestorage.moviestorage.vo.VideoVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 영상 조회와 저장을 담당한다.
 */
@Slf4j
@Service
public class VideoService {

    private final VideoRepository videoRepository;

    /**
     * 영상 서비스를 생성한다.
     *
     * @param videoRepository 영상 저장소
     */
    @Autowired
    public VideoService(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    /**
     * 메인 화면에 노출할 추천 영상 목록을 조회한다.
     *
     * @return 추천 영상 목록
     */
    public List<VideoVO> findFeatured() {
        return new ArrayList<>(videoRepository.findAllByFeaturedTrueOrderByScoreDesc());
    }

    /**
     * 전체 영상 목록을 조회한다.
     *
     * @return 영상 목록
     */
    public List<VideoVO> findAll() {
        return new ArrayList<>(videoRepository.findAll());
    }

    /**
     * 식별자로 영상을 조회한다.
     *
     * @param id 영상 식별자
     * @return 영상 엔티티
     */
    public VideoVO findById(long id) {
        return videoRepository.findById(id);
    }

    /**
     * 제목 일부로 영상 목록을 조회한다.
     *
     * @param title 검색할 제목 키워드
     * @return 영상 목록
     */
    public List<VideoVO> findByTitle(String title) {
        return new ArrayList<>(videoRepository.findAllByTitleContaining(title));
    }

    /**
     * 영상을 저장한다.
     *
     * @param videoVO 저장할 영상
     * @return 저장된 영상
     */
    public VideoVO save(VideoVO videoVO) {
        return videoRepository.save(videoVO);
    }
}
