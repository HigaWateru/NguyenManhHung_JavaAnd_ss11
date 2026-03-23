package utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB_Connection {
    public static Connection connection;
    public static Connection getConnection() {
        try {
            if(connection == null || connection.isClosed())
                connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/medicalappointmentdb?useSSL=false&serverTimezone=UTC",
                    "root",
                    "Kepler-37b");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }
}
