package com.moviestorage.moviestorage.repository;

import com.moviestorage.moviestorage.vo.UserVO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 사용자 엔티티에 대한 JPA 저장소를 제공한다.
 */
@Repository
public interface UserRepository extends JpaRepository<UserVO, Long> {

    /**
     * 식별자로 사용자를 조회한다.
     *
     * @param id 사용자 식별자
     * @return 사용자 엔티티
     */
    UserVO findUserById(long id);

    /**
     * 이름으로 사용자 목록을 조회한다.
     *
     * @param name 사용자 이름
     * @return 사용자 목록
     */
    List<UserVO> findUserByName(String name);

    /**
     * 사용자명으로 사용자를 조회한다.
     *
     * @param username 사용자명
     * @return 사용자 Optional
     */
    Optional<UserVO> findByUsername(String username);
}
