package com.moviestorage.moviestorage.controller;

import com.moviestorage.moviestorage.service.VideoService;
import com.moviestorage.moviestorage.vo.VideoVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 홈 화면에서 사용하는 영상 및 검색 API를 제공한다.
 */
@Slf4j
@RestController
@RequestMapping("/api")
@Tag(name = "Content", description = "영상 및 검색 API")
public class HomeController {

    private final VideoService videoService;

    /**
     * 홈 컨트롤러를 생성한다.
     *
     * @param videoService 영상 서비스
     */
    public HomeController(VideoService videoService) {
        this.videoService = videoService;
    }

    /**
     * 메인 화면 추천 영상 4개를 조회한다.
     *
     * @return 추천 영상 목록 응답
     */
    @GetMapping("/videos/featured")
    @Operation(summary = "추천 영상 조회", description = "메인 화면에 노출할 추천 영상 목록을 조회한다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "추천 영상 조회 성공")
    })
    public ResponseEntity<List<VideoVO>> featuredVideos() {
        log.debug("featuredVideos");
        return ResponseEntity.ok(videoService.findFeatured());
    }

    /**
     * 전체 영상 목록을 조회한다.
     *
     * @return 영상 목록 응답
     */
    @GetMapping("/videos")
    @Operation(summary = "영상 목록 조회", description = "전체 영상 목록을 조회한다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "영상 목록 조회 성공")
    })
    public ResponseEntity<List<VideoVO>> videoList() {
        log.debug("videoList");
        return ResponseEntity.ok(videoService.findAll());
    }

    /**
     * 식별자로 영상 상세 정보를 조회한다.
     *
     * @param id 영상 식별자
     * @return 영상 상세 응답, 없으면 404
     */
    @GetMapping("/videos/{id}")
    @Operation(summary = "영상 상세 조회", description = "식별자로 영상 상세 정보를 조회한다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "영상 상세 조회 성공"),
            @ApiResponse(responseCode = "404", description = "영상이 존재하지 않음")
    })
    public ResponseEntity<VideoVO> videoDetail(@PathVariable long id) {
        log.debug("videoDetail: {}", id);
        VideoVO video = videoService.findById(id);
        if (video == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(video);
    }

    /**
     * 키워드로 영상을 검색한다.
     *
     * @param keyword 검색 키워드
     * @param searchType 검색 타입
     * @return 검색 결과 응답
     */
    @GetMapping("/search")
    @Operation(summary = "영상 검색", description = "키워드로 영상 목록을 검색한다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "검색 성공")
    })
    public ResponseEntity<List<VideoVO>> search(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "all") String searchType
    ) {
        log.debug("search keyword: {}, type: {}", keyword, searchType);
        List<VideoVO> results = videoService.findByTitle(keyword);
        return ResponseEntity.ok(results);
    }
}
