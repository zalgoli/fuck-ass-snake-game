import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Database {
    private static final String URL = "jdbc:sqlite:scores.db";

    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static void initialize(){
        try(Connection conn = DriverManager.getConnection(URL)){
            String sql = "CREATE TABLE IF NOT EXISTS scores (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "name TEXT NOT NULL," +
                        "score INTEGER NOT NULL)";
            conn.createStatement().execute(sql);
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static void saveScore(String name, int score){
        try (Connection conn = DriverManager.getConnection(URL)){
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO scores (name, score) VALUES (?, ?)");
            ps.setString(1, name);
            ps.setInt(2, score);
            ps.executeUpdate();
        } catch(SQLException e){
            e.printStackTrace();
        }
    }

    public static List<PlayerScore> getTopTen(){
        List<PlayerScore> list = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(URL)){
            PreparedStatement ps = conn.prepareStatement(
                    "SELECT name, score FROM scores ORDER BY score DESC LIMIT 10");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                list.add(new PlayerScore(rs.getString("name"), rs.getInt("score")));
            }
        } catch(SQLException e){
            e.printStackTrace();
        }
        return list;
    }
}
