package com.moviestorage.moviestorage.vo;

import com.moviestorage.moviestorage.type.MediaType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Comment;

import java.util.List;

/**
 * 영화/드라마 등 영상 콘텐츠 정보를 저장하는 엔티티다.
 */
@Entity(name = "videos")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VideoVO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Comment("제목")
    @Column(nullable = false, length = 100)
    private String title;

    @Comment("감독")
    @Column(length = 100)
    private String directors;

//    @Comment("배우")
//    @Column(length = 30)
//    private String casting;

    @Comment("배우 리스트")
    @Column(length = 100)
    @OneToMany
    private List<ActorVO> castActors;

    @Comment("한줄요약")
    @Column()
    private String summary;

    @Comment("한줄요약")
    @Column(columnDefinition = "TEXT", length = 100000)
    private String overview;

    @Comment("관람연령등급")
    @Column(length = 30)
    private String ageRatings;

    @Comment("평점")
    @Column(length = 30)
    @ColumnDefault("0")
    private float score;

    @Comment("분류")
    @Column(length = 30)
    private MediaType mediaType;

    @Comment("개봉 연도")
    @Column(name = "release_year")
    private Integer releaseYear;

    @Comment("상영 시간 또는 시즌 정보")
    @Column(length = 50)
    private String runtime;

    @Comment("장르")
    @Column(length = 100)
    private String genre;

    @Comment("포스터 URL")
    @Column(name = "poster_url", length = 500)
    private String posterUrl;

    @Comment("메인 화면 추천 콘텐츠 여부")
    @Column(nullable = false)
    private boolean featured;

    /**
     * 영상 평점을 10점 만점 기준으로 정규화해 반환한다.
     * 기존 100점 환산값(예: 84)은 8.4로 변환한다.
     *
     * @return 10점 만점 기준 평점
     */
    public float getScore() {
        float normalized = score > 10.0f ? score / 10.0f : score;
        normalized = Math.min(normalized, 10.0f);
        return Math.round(normalized * 10.0f) / 10.0f;
    }

    /**
     * 영상 엔티티의 주요 정보를 문자열로 반환한다.
     *
     * @return 영상 요약 문자열
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        return sb.append("ID: ").append(id)
                .append(", title: ").append(title)
                .append(", directors: ").append(directors)
                .append(", summary: ").append(summary)
                .append(", overview: ").append(overview)
                .append(", ageRatings: ").append(ageRatings)
                .append(", score: ").append(getScore())
                .append(", mediaType: ").append(mediaType)
                .append(", releaseYear: ").append(releaseYear)
                .append(", runtime: ").append(runtime)
                .append(", genre: ").append(genre)
                .append(", featured: ").append(featured)
                .toString();
    }
}
