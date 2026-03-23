package dao;

import entity.Doctor;
import utility.DB_Context;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DoctorDAOImpl implements DoctorDAO{
    @Override
    public void getAll() {
        try(Connection connection = DB_Context.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("select d.doctor_id, d.doctor_name, s.specialty_name as specialty from doctors d join specialties s on d.specialty_id = s.specialty_id");
            ResultSet resultSet = preparedStatement.executeQuery();) {
            while (resultSet.next()) System.out.println(resultSet.getInt("doctor_id") + " | " + resultSet.getString("doctor_name") + " | " + resultSet.getString("specialty"));
        } catch (SQLException e) {
            System.out.println("Lỗi lấy danh sách");
        }
    }
    @Override
    public void insert(Doctor doctor) {
        try (Connection connection = DB_Context.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement("insert into doctors(doctor_name, specialty_id) values (?, ?)")) {
            preparedStatement.setString(1, doctor.getName());
            preparedStatement.setInt(2, doctor.getSpecialtyId());
            int rows = preparedStatement.executeUpdate();

            if (rows > 0) {
                System.out.println("Thêm bác sĩ thành công!");
            }
        } catch (SQLException e) {
            System.out.println("Lỗi thêm bác sĩ: " + e.getMessage());
        }
    }

    @Override
    public void countBySpecialty() {
        try (Connection connection = DB_Context.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement("""
            select s.specialty_name, count(d.doctor_id) as total from specialties s
            left join doctors d on s.specialty_id = d.specialty_id group by s.specialty_id, s.specialty_name
        """);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) System.out.println(resultSet.getString("specialty_name") + ": " + resultSet.getInt("total"));
        } catch (SQLException e) {
            System.out.println("Lỗi thống kê!");
        }
    }
}
