import java.sql.*;

public class CheckFeaturedData {
    public static void main(String[] args) throws Exception {
        Class.forName("org.mariadb.jdbc.Driver");
        try (Connection conn = DriverManager.getConnection(
                "jdbc:mariadb://bansakdo.synology.me:61190/moviestorage",
                "moviestorageApp",
                "Qwer1234!@#$")) {
            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery("select count(*) from videos")) {
                rs.next();
                System.out.println("VIDEOS_TOTAL=" + rs.getInt(1));
            }
            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery("select count(*) from actors")) {
                rs.next();
                System.out.println("ACTORS_TOTAL=" + rs.getInt(1));
            }
            System.out.println("[all videos]");
            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery("select id, title, score, featured from videos order by id asc")) {
                while (rs.next()) {
                    System.out.println(rs.getLong(1) + " | " + rs.getString(2) + " | " + rs.getString(3) + " | " + rs.getString(4));
                }
            }

            int count = 0;
            System.out.println("[featured]");
            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery("select id, title, score, release_year, featured from videos where featured = 1 order by score desc, id asc")) {
                while (rs.next()) {
                    count++;
                    System.out.println(rs.getLong(1) + " | " + rs.getString(2) + " | " + rs.getString(3) + " | " + rs.getString(4) + " | " + rs.getString(5));
                }
            }
            System.out.println("COUNT=" + count);
        }
    }
}
