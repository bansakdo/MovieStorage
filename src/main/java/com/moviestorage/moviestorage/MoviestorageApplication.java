package com.moviestorage.moviestorage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Movie Storage 스프링 부트 애플리케이션의 진입점이다.
 */
@SpringBootApplication
public class MoviestorageApplication {

    /**
     * 애플리케이션을 시작한다.
     *
     * @param args 실행 인자
     */
    public static void main(String[] args) {
        SpringApplication.run(MoviestorageApplication.class, args);
    }
}
