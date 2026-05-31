package com.moviestorage.moviestorage.repository;

import com.moviestorage.moviestorage.vo.ActorVO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 배우 엔티티에 대한 JPA 저장소를 제공한다.
 */
@Repository
public interface ActorRepository extends JpaRepository<ActorVO, Long> {

    /**
     * 식별자로 배우를 조회한다.
     *
     * @param id 배우 식별자
     * @return 배우 엔티티
     */
    ActorVO findActorById(long id);

    /**
     * 이름으로 배우 목록을 조회한다.
     *
     * @param name 배우 이름
     * @return 배우 목록
     */
    List<ActorVO> findActorByName(String name);
}
