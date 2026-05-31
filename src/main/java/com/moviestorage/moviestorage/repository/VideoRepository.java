package com.moviestorage.moviestorage.repository;

import com.moviestorage.moviestorage.vo.ActorVO;
import com.moviestorage.moviestorage.vo.VideoVO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 영상 엔티티에 대한 JPA 저장소를 제공한다.
 */
@Repository
public interface VideoRepository extends JpaRepository<VideoVO, Long> {

    /**
     * 식별자로 영상을 조회한다.
     *
     * @param id 영상 식별자
     * @return 영상 엔티티
     */
    public VideoVO findById(long id);

    /**
     * 제목과 정확히 일치하는 영상 목록을 조회한다.
     *
     * @param title 제목
     * @return 영상 목록
     */
    public List<VideoVO> findByTitle(String title);

    /**
     * 제목 일부가 포함된 영상 목록을 조회한다.
     *
     * @param title 제목 키워드
     * @return 영상 목록
     */
    public List<VideoVO> findAllByTitleContaining(String title);

    /**
     * 특정 배우가 포함된 영상 목록을 조회한다.
     *
     * @param actorVO 배우 엔티티
     * @return 영상 목록
     */
    public List<VideoVO> findByCastActorsContaining(ActorVO actorVO);

    /**
     * 메인 화면에 노출할 추천 영상 목록을 평점 순으로 조회한다.
     *
     * @return 추천 영상 목록
     */
    List<VideoVO> findAllByFeaturedTrueOrderByScoreDesc();
}
