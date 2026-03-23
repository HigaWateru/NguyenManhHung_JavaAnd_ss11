package repository;

import utility.DB_Utility;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;

public class PatientRepo {
    public String sanitize(String input) {
        return input.replaceAll("[';\\-]", "");
    }
    public ResultSet search(String input) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            connection = DB_Utility.getConnection();
            preparedStatement = connection.prepareStatement("select * from patients where full_name = ?");
            preparedStatement.setString(1, sanitize(input));
            resultSet = preparedStatement.executeQuery();
            return resultSet;
        } catch (SQLException e) {
            DB_Utility.closeAll(connection, preparedStatement, resultSet);
            throw new RuntimeException(e);
        }
    }
}
