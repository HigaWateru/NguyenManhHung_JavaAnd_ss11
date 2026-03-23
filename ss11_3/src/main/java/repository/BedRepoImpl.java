package repository;

import entity.Bed;
import utility.DB_Utility;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BedRepoImpl {
    public List<Bed> getBeds() {
        List<Bed> list = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            connection = DB_Utility.getConnection();
            preparedStatement = connection.prepareStatement("select * from beds");
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Bed bed = new Bed(
                        resultSet.getInt("bed_id"),
                        String.valueOf(resultSet.getString("bed_status"))
                );
                list.add(bed);
            }
        } catch(SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DB_Utility.closeAll(connection, preparedStatement, resultSet);
        }
        return list;
    }
    public void update(int id) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            connection = DB_Utility.getConnection();
            preparedStatement = connection.prepareStatement("update beds set bed_status = ? where bed_id = ?");
            preparedStatement.setString(1, "Empty");
            preparedStatement.setString(2, String.valueOf(id));

            int row = preparedStatement.executeUpdate();
            if(row > 0) System.out.println("Cập nhật thành công");
            else System.out.println("ID giường không tồn tại");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DB_Utility.closeAll(connection, preparedStatement, resultSet);
        }
    }
}
