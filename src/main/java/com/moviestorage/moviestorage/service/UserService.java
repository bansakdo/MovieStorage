package com.moviestorage.moviestorage.service;

import com.moviestorage.moviestorage.repository.UserRepository;
import com.moviestorage.moviestorage.vo.UserVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 사용자 조회 관련 비즈니스 로직을 제공한다.
 */
@Slf4j
@Service
public class UserService {

    private final UserRepository userRepository;

    /**
     * 사용자 서비스를 생성한다.
     *
     * @param userRepository 사용자 저장소
     */
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * 전체 사용자 목록을 조회한다.
     *
     * @return 사용자 목록
     */
    public List<UserVO> getAllUsers() {
        return userRepository.findAll();
    }

    /**
     * 사용자 존재 여부를 확인한다.
     *
     * @param userVO 사용자 정보
     * @return 존재 여부
     */
    public boolean isExistUser(UserVO userVO) {
        return userRepository.findByUsername(userVO.getUsername()).isPresent();
    }

    /**
     * 사용자명을 기준으로 사용자 정보를 조회한다.
     *
     * @param username 사용자명
     * @return 사용자 엔티티, 없으면 null
     */
    public UserVO retrieveUser(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }
}
