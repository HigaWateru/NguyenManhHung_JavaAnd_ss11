package utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB_Context {
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital_db?useSSL=false&serverTimezone=UTC",
                "root",
                "Kepler-37b"
        );
    }
}
