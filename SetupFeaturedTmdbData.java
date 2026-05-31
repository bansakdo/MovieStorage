import java.sql.*;
import java.util.*;

public class SetupFeaturedTmdbData {

    record ActorData(String name, int gender, String role, String profile) {}
    record ContentData(
            String title,
            String directors,
            String summary,
            String overview,
            String ageRatings,
            float score,
            int mediaType,
            Integer releaseYear,
            String runtime,
            String genre,
            String posterUrl,
            boolean featured,
            List<ActorData> cast
    ) {}

    public static void main(String[] args) throws Exception {
        List<ContentData> contents = List.of(
                new ContentData(
                        "브레이킹 배드",
                        "빈스 길리건",
                        "2008년 1월 AMC에서 방영을 시작한 범죄 스릴러 시리즈.",
                        "2008년 1월 AMC에서 방영을 시작한 범죄 스릴러. Breaking Bad는 막가기를 뜻하는 미국 남부 지방의 속어이다. 한때 노벨화학상까지 바라 볼 정도로 뛰어난 과학자였던 고등학교 화학 교사 월터 화이트는 자신의 폐암 선고와 가족에게 남겨질 미래를 마주한 뒤, 전 제자 제시 핑크맨과 함께 마약 제조에 손을 댄다. 평범했던 가장이 점점 냉혹한 범죄자로 변모해 가는 과정을 그린 작품이다.",
                        "19",
                        89.0f,
                        0,
                        2008,
                        "시즌 5",
                        "드라마, 범죄",
                        "https://media.themoviedb.org/t/p/w300_and_h450_face/ztkUQFLlC19CCMYHW9o1zWhJRNq.jpg",
                        true,
                        List.of(
                                new ActorData("브라이언 크랜스턴", 0, "Walter White", "https://media.themoviedb.org/t/p/w138_and_h175_face/7Jahy5LZX2Fo8fGJltMreAI49hC.jpg"),
                                new ActorData("아론 폴", 0, "Jesse Pinkman", "https://media.themoviedb.org/t/p/w138_and_h175_face/8Ac9uuoYwZoYVAIJfRLzzLsGGJn.jpg"),
                                new ActorData("애나 건", 1, "Skyler White", "https://media.themoviedb.org/t/p/w138_and_h175_face/adppyeu1a4REN3khtgmXusrapFi.jpg"),
                                new ActorData("RJ 미티", 0, "Walter White Jr.", "https://media.themoviedb.org/t/p/w138_and_h175_face/sNPA92ZrssYhlaB1UA2pWcLD9db.jpg"),
                                new ActorData("딘 노리스", 0, "Hank Schrader", "https://media.themoviedb.org/t/p/w138_and_h175_face/mKRrEbsxAX3ro700HsViFArRM7l.jpg")
                        )
                ),
                new ContentData(
                        "기생충",
                        "봉준호",
                        "행복은 나눌수록 커지잖아요",
                        "전원 백수로 살 길 막막하지만 사이는 좋은 기택 가족. 장남 기우에게 명문대생 친구가 연결시켜 준 고액 과외 자리는 모처럼 싹튼 고정수입의 희망이다. 온 가족의 도움과 기대 속에 박 사장 집으로 향하는 기우. 글로벌 IT기업 CEO인 박 사장의 저택에 도착하자 젊고 아름다운 사모님 연교가 기우를 맞이한다. 이후 기택 가족은 조금씩 박 사장 가족의 삶 깊숙이 스며들고, 두 가족의 만남은 예기치 못한 방향으로 치닫는다.",
                        "15",
                        85.0f,
                        1,
                        2019,
                        "2h 11m",
                        "코미디, 스릴러, 드라마",
                        "https://media.themoviedb.org/t/p/w300_and_h450_face/jBh7xyxKJqhW7NcOl7ScAFYwzW7.jpg",
                        true,
                        List.of(
                                new ActorData("송강호", 0, "Kim Ki-taek", "https://media.themoviedb.org/t/p/w138_and_h175_face/7dw9wIpFZ5nJZ3zqrue8t7hUUgQ.jpg"),
                                new ActorData("이선균", 0, "Park Dong-ik", "https://media.themoviedb.org/t/p/w138_and_h175_face/nHFBbSFohzOUOvMxPVwe3Es2nJw.jpg"),
                                new ActorData("조여정", 1, "Yeon-kyo", "https://media.themoviedb.org/t/p/w138_and_h175_face/5MgWM8pkUiYkj9MEaEpO0Ir1FD9.jpg"),
                                new ActorData("최우식", 0, "Ki-woo", "https://media.themoviedb.org/t/p/w138_and_h175_face/hRDiuKWwe156zRjEu826eci7H3r.jpg"),
                                new ActorData("박소담", 1, "Ki-jung", "https://media.themoviedb.org/t/p/w138_and_h175_face/fGVOikpvivopeATDy6ZzLdKYXDu.jpg")
                        )
                ),
                new ContentData(
                        "인터스텔라",
                        "크리스토퍼 놀란",
                        "우린 답을 찾을 것이다, 늘 그랬듯이",
                        "세계 각국의 정부와 경제가 완전히 붕괴된 미래가 다가온다. 지난 20세기에 범한 잘못이 전 세계적인 식량 부족을 불러왔고, NASA도 해체되었다. 나사 소속 우주비행사였던 쿠퍼는 지구에 몰아친 식량난으로 옥수수나 키우며 살고 있다. 그러던 어느 날, 딸 머피와 함께 미지의 좌표를 쫓던 그는 극비리에 재건된 NASA 시설에 도착하고 인류를 구하기 위한 우주 탐사 임무에 참여하게 된다.",
                        "12",
                        85.0f,
                        1,
                        2014,
                        "2h 49m",
                        "모험, 드라마, SF",
                        "https://media.themoviedb.org/t/p/w300_and_h450_face/gEU2QniE6E77NI6lCU6MxlNBvIx.jpg",
                        true,
                        List.of(
                                new ActorData("매튜 매커너히", 0, "Cooper", "https://media.themoviedb.org/t/p/w138_and_h175_face/lCySuYjhXix3FzQdS4oceDDrXKI.jpg"),
                                new ActorData("앤 해서웨이", 1, "Brand", "https://media.themoviedb.org/t/p/w138_and_h175_face/nbccV2pMoyLTCeg5DQip24Eq0Jp.jpg"),
                                new ActorData("마이클 케인", 0, "Professor Brand", "https://media.themoviedb.org/t/p/w138_and_h175_face/bVZRMlpjTAO2pJK6v90buFgVbSW.jpg"),
                                new ActorData("제시카 차스테인", 1, "Murph", "https://media.themoviedb.org/t/p/w138_and_h175_face/lodMzLKSdrPcBry6TdoDsMN3Vge.jpg"),
                                new ActorData("케이시 애플렉", 0, "Tom", "https://media.themoviedb.org/t/p/w138_and_h175_face/304ilSygaCRWykoBWAL67TOw8g9.jpg")
                        )
                ),
                new ContentData(
                        "인셉션",
                        "크리스토퍼 놀란",
                        "생각을 훔치는 거대한 전쟁",
                        "타인의 꿈에 들어가 생각을 훔치는 특수 보안요원 코브. 그를 이용해 라이벌 기업의 정보를 빼내고자 하는 사이토는 코브에게 생각을 훔치는 것이 아닌, 생각을 심는 ‘인셉션’ 작전을 제안한다. 성공 조건으로 국제적인 수배자가 되어있는 코브의 신분을 바꿔주겠다는 거부할 수 없는 제안을 하고, 사랑하는 아이들에게 돌아가기 위해 그 제안을 받아들인다. 최강의 팀을 구성, 표적인 피셔에게 접근해서 ‘인셉션’ 작전을 실행하지만 예기치 못한 사건들과 마주하게 된다.",
                        "12",
                        84.0f,
                        1,
                        2010,
                        "2h 28m",
                        "액션, SF, 모험",
                        "https://media.themoviedb.org/t/p/w300_and_h450_face/atSxEGstxXRoSKDQFBgqQ5lpGSt.jpg",
                        true,
                        List.of(
                                new ActorData("레오나르도 디카프리오", 0, "Dom Cobb", "https://media.themoviedb.org/t/p/w138_and_h175_face/vo4fltT9zZ1kH8nhLetz8MED6jp.jpg"),
                                new ActorData("조셉 고든레빗", 0, "Arthur", "https://media.themoviedb.org/t/p/w138_and_h175_face/z2FA8js799xqtfiFjBTicFYdfk.jpg"),
                                new ActorData("와타나베 켄", 0, "Saito", "https://media.themoviedb.org/t/p/w138_and_h175_face/w2t30L5Cmr34myAaUobLoSgsLfS.jpg"),
                                new ActorData("톰 하디", 0, "Eames", "https://media.themoviedb.org/t/p/w138_and_h175_face/d81K0RH8UX7tZj49tZaQhZ9ewH.jpg"),
                                new ActorData("엘리엇 페이지", 2, "Ariadne", "https://media.themoviedb.org/t/p/w138_and_h175_face/nXO8DE4biVXY4UDYP0NdIY1zvXS.jpg")
                        )
                )
        );

        Class.forName("org.mariadb.jdbc.Driver");
        try (Connection conn = DriverManager.getConnection(
                "jdbc:mariadb://bansakdo.synology.me:61190/moviestorage",
                "moviestorageApp",
                "Qwer1234!@#$")) {
            conn.setAutoCommit(false);

            addColumnIfMissing(conn, "videos", "release_year", "INT NULL");
            addColumnIfMissing(conn, "videos", "runtime", "VARCHAR(50) NULL");
            addColumnIfMissing(conn, "videos", "genre", "VARCHAR(100) NULL");
            addColumnIfMissing(conn, "videos", "poster_url", "VARCHAR(500) NULL");
            addColumnIfMissing(conn, "videos", "featured", "TINYINT(1) NOT NULL DEFAULT 0");
            addColumnIfMissing(conn, "actors", "role", "VARCHAR(100) NULL");

            try (Statement st = conn.createStatement()) {
                st.executeUpdate("UPDATE videos SET featured = 0");
            }

            for (ContentData content : contents) {
                long videoId = upsertVideo(conn, content);
                clearVideoActors(conn, videoId);
                for (ActorData actor : content.cast()) {
                    long actorId = upsertActor(conn, actor);
                    linkVideoActor(conn, videoId, actorId);
                }
            }

            conn.commit();
        }
    }

    private static void addColumnIfMissing(Connection conn, String tableName, String columnName, String columnDefinition) throws Exception {
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT COUNT(*) FROM information_schema.columns WHERE table_schema = database() AND table_name = ? AND column_name = ?")) {
            ps.setString(1, tableName);
            ps.setString(2, columnName);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                if (rs.getInt(1) == 0) {
                    try (Statement st = conn.createStatement()) {
                        st.executeUpdate("ALTER TABLE " + tableName + " ADD COLUMN " + columnName + " " + columnDefinition);
                    }
                }
            }
        }
    }

    private static long upsertVideo(Connection conn, ContentData content) throws Exception {
        Long existingId = null;
        try (PreparedStatement ps = conn.prepareStatement("SELECT id FROM videos WHERE title = ? LIMIT 1")) {
            ps.setString(1, content.title());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    existingId = rs.getLong(1);
                }
            }
        }

        if (existingId != null) {
            try (PreparedStatement ps = conn.prepareStatement(
                    "UPDATE videos SET directors = ?, summary = ?, overview = ?, age_ratings = ?, score = ?, media_type = ?, release_year = ?, runtime = ?, genre = ?, poster_url = ?, featured = ? WHERE id = ?")) {
                fillVideo(ps, content);
                ps.setLong(12, existingId);
                ps.executeUpdate();
            }
            return existingId;
        }

        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO videos (title, directors, summary, overview, age_ratings, score, media_type, release_year, runtime, genre, poster_url, featured) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
                Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, content.title());
            fillVideoWithoutTitle(ps, content, 2);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                rs.next();
                return rs.getLong(1);
            }
        }
    }

    private static void fillVideo(PreparedStatement ps, ContentData content) throws Exception {
        ps.setString(1, content.directors());
        ps.setString(2, content.summary());
        ps.setString(3, content.overview());
        ps.setString(4, content.ageRatings());
        ps.setFloat(5, content.score());
        ps.setInt(6, content.mediaType());
        if (content.releaseYear() == null) ps.setNull(7, Types.INTEGER); else ps.setInt(7, content.releaseYear());
        ps.setString(8, content.runtime());
        ps.setString(9, content.genre());
        ps.setString(10, content.posterUrl());
        ps.setBoolean(11, content.featured());
    }

    private static void fillVideoWithoutTitle(PreparedStatement ps, ContentData content, int startIndex) throws Exception {
        ps.setString(startIndex, content.directors());
        ps.setString(startIndex + 1, content.summary());
        ps.setString(startIndex + 2, content.overview());
        ps.setString(startIndex + 3, content.ageRatings());
        ps.setFloat(startIndex + 4, content.score());
        ps.setInt(startIndex + 5, content.mediaType());
        if (content.releaseYear() == null) ps.setNull(startIndex + 6, Types.INTEGER); else ps.setInt(startIndex + 6, content.releaseYear());
        ps.setString(startIndex + 7, content.runtime());
        ps.setString(startIndex + 8, content.genre());
        ps.setString(startIndex + 9, content.posterUrl());
        ps.setBoolean(startIndex + 10, content.featured());
    }

    private static long upsertActor(Connection conn, ActorData actor) throws Exception {
        Long existingId = null;
        try (PreparedStatement ps = conn.prepareStatement("SELECT id FROM actors WHERE name = ? LIMIT 1")) {
            ps.setString(1, actor.name());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    existingId = rs.getLong(1);
                }
            }
        }

        if (existingId != null) {
            try (PreparedStatement ps = conn.prepareStatement("UPDATE actors SET profile = ?, gender = ?, role = ? WHERE id = ?")) {
                ps.setString(1, actor.profile());
                ps.setInt(2, actor.gender());
                ps.setString(3, actor.role());
                ps.setLong(4, existingId);
                ps.executeUpdate();
            }
            return existingId;
        }

        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO actors (name, birthday, profile, gender, birthplace, role) VALUES (?, NULL, ?, ?, NULL, ?)",
                Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, actor.name());
            ps.setString(2, actor.profile());
            ps.setInt(3, actor.gender());
            ps.setString(4, actor.role());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                rs.next();
                return rs.getLong(1);
            }
        }
    }

    private static void clearVideoActors(Connection conn, long videoId) throws Exception {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM videos_cast_actors WHERE videos_id = ?")) {
            ps.setLong(1, videoId);
            ps.executeUpdate();
        }
    }

    private static void linkVideoActor(Connection conn, long videoId, long actorId) throws Exception {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO videos_cast_actors (videos_id, cast_actors_id) SELECT ?, ? FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM videos_cast_actors WHERE videos_id = ? AND cast_actors_id = ?)")) {
            ps.setLong(1, videoId);
            ps.setLong(2, actorId);
            ps.setLong(3, videoId);
            ps.setLong(4, actorId);
            ps.executeUpdate();
        }
    }
}
