package com.moviestorage.moviestorage.controller;

import com.moviestorage.moviestorage.vo.SearchAllVO;
import com.moviestorage.moviestorage.vo.VideoVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 상세 검색용 API를 제공한다.
 */
@RestController
@RequestMapping("/api")
@Tag(name = "Search", description = "세부 검색 API")
public class SearchController {

    /**
     * 전체 검색 결과를 반환한다.
     *
     * @param keyword 검색어
     * @return 전체 검색 결과 객체
     */
    @GetMapping("/search/all/{keyword}")
    @Operation(summary = "전체 검색", description = "영상, 인물 등 통합 검색 결과를 반환한다.")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "검색 성공")})
    public SearchAllVO searchAll(@PathVariable String keyword){

        SearchAllVO result = new SearchAllVO();

        return result;
    }


    /**
     * 영상 검색 결과 하나를 반환한다.
     *
     * @param keyword 검색어
     * @return 영상 검색 결과 객체
     */
    @GetMapping("/search/video/{keyword}")
    @Operation(summary = "영상 상세 검색", description = "영상 검색 결과 하나를 반환한다.")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "검색 성공")})
    public VideoVO searchVideo(@PathVariable String keyword) {

        VideoVO result = new VideoVO();

        return result;
    }
}
