import java.sql.*;

public class DBConnection {
    private static final String url = "jdbc:mysql://localhost:3306/CINEMA";
    private static final String user = "root";
    private static final String password = "password";

    public static Connection getConnection () throws SQLException {
        return DriverManager.getConnection(url,user,password);
    }
}
