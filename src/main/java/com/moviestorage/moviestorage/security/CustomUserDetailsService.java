package com.moviestorage.moviestorage.security;

import com.moviestorage.moviestorage.repository.UserRepository;
import com.moviestorage.moviestorage.vo.UserVO;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * DB의 사용자 정보를 Spring Security UserDetails로 변환한다.
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    /**
     * 사용자 인증 서비스를 생성한다.
     *
     * @param userRepository 사용자 저장소
     */
    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * 사용자명으로 사용자를 조회해 Spring Security 사용자 객체로 변환한다.
     *
     * @param username 사용자명
     * @return UserDetails 객체
     * @throws UsernameNotFoundException 사용자를 찾지 못한 경우
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserVO user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("사용자를 찾을 수 없습니다: " + username));

        String role = (user.getRole() == null || user.getRole().isBlank()) ? "USER" : user.getRole().trim().toUpperCase();

        return User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .roles(role)
                .build();
    }
}
