package com.moviestorage.moviestorage.repository;

import com.moviestorage.moviestorage.vo.UserVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 사용자 조회용 MyBatis 매퍼를 제공한다.
 */
@Mapper
public interface UserMapper {

    /**
     * 전체 사용자 목록을 조회한다.
     *
     * @return 사용자 목록
     * @throws Exception 조회 실패
     */
    List<UserVO> selectAllUsers() throws Exception;

    /**
     * 사용자 존재 여부를 확인한다.
     *
     * @param userVO 사용자 정보
     * @return 존재 여부
     * @throws Exception 조회 실패
     */
    boolean isExistUser(UserVO userVO) throws Exception;

    /**
     * 사용자명으로 사용자 정보를 조회한다.
     *
     * @param username 사용자명
     * @return 사용자 엔티티
     * @throws Exception 조회 실패
     */
    UserVO retrieveUser(String username) throws Exception;
}
