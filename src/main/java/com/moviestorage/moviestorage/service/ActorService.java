package com.moviestorage.moviestorage.service;

import com.moviestorage.moviestorage.repository.ActorRepository;
import com.moviestorage.moviestorage.vo.ActorVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 배우 조회와 저장을 담당한다.
 */
@Service
public class ActorService {

    private final ActorRepository actorRepository;

    /**
     * 배우 서비스를 생성한다.
     *
     * @param actorRepository 배우 저장소
     */
    @Autowired
    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    /**
     * 전체 배우 목록을 조회한다.
     *
     * @return 배우 목록
     */
    public List<ActorVO> findAll() {
        return new ArrayList<>(actorRepository.findAll());
    }

    /**
     * 식별자로 배우를 조회한다.
     *
     * @param id 배우 식별자
     * @return 배우 엔티티
     */
    public ActorVO findById(Long id) {
        return actorRepository.findActorById(id);
    }

    /**
     * 문자열 식별자를 long으로 변환해 배우를 조회한다.
     *
     * @param sId 문자열 식별자
     * @return 배우 엔티티
     */
    public ActorVO findById(String sId) {
        long id = Long.parseLong(sId);
        return actorRepository.findActorById(id);
    }

    /**
     * 이름으로 배우 목록을 조회한다.
     *
     * @param name 배우 이름
     * @return 배우 목록
     */
    public List<ActorVO> findByName(String name) {
        return new ArrayList<>(actorRepository.findActorByName(name));
    }

    /**
     * 배우를 저장한다.
     *
     * @param actorVO 저장할 배우
     * @return 저장된 배우
     */
    public ActorVO save(ActorVO actorVO) {
        actorRepository.save(actorVO);
        return actorVO;
    }

    /**
     * 배우 정보를 수정한다.
     *
     * @param actorVO 수정할 배우
     */
    public void update(ActorVO actorVO) {
        if (actorVO.getId() == 0L) {
            save(actorVO);
        }
        ActorVO actor = actorRepository.findActorById(actorVO.getId());

        if (actor != null) {
            actorRepository.save(actorVO);
        }
    }
}
