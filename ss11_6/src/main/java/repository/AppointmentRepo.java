package repository;

import entity.Appointment;
import utility.DB_Connection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentRepo {

    private Connection connection = DB_Connection.getConnection();

    public void addAppointment(Appointment appointment) {
        try (PreparedStatement preparedStatement = connection.prepareStatement("insert into appointments (patient_name, appointment_date, doctor_name, status) values (?, ?, ?, ?)")) {
            preparedStatement.setString(1, appointment.getPatientName());
            preparedStatement.setDate(2, (Date) appointment.getAppointmentDate());
            preparedStatement.setString(3, appointment.getDoctorName());
            preparedStatement.setString(4, appointment.getStatus());
            preparedStatement.executeUpdate();
            System.out.println("Thêm thành công!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateAppointment(Appointment appointment) {
        try (PreparedStatement preparedStatement = connection.prepareStatement("update appointments set patient_name=?, appointment_date=?, doctor_name=?, status=? where id=?")) {
            preparedStatement.setString(1, appointment.getPatientName());
            preparedStatement.setDate(2, (Date) appointment.getAppointmentDate());
            preparedStatement.setString(3, appointment.getDoctorName());
            preparedStatement.setString(4, appointment.getStatus());
            preparedStatement.setInt(5, appointment.getId());
            preparedStatement.executeUpdate();
            System.out.println("Cập nhật thành công!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteAppointment(int id) {
        try (PreparedStatement preparedStatement = connection.prepareStatement("delete from appointments where id=?")) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
            System.out.println("Xóa thành công!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Appointment getAppointmentById(int id) {
        try (PreparedStatement preparedStatement = connection.prepareStatement("select * from appointments where id=?")) {
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                return new Appointment(
                        resultSet.getInt("id"),
                        resultSet.getString("patient_name"),
                        resultSet.getDate("appointment_date"),
                        resultSet.getString("doctor_name"),
                        resultSet.getString("status")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Appointment> getAllAppointments() {
        List<Appointment> list = new ArrayList<>();
        try (PreparedStatement preparedStatement = connection.prepareStatement("select * from appointments")) {
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                list.add(new Appointment(
                        resultSet.getInt("id"),
                        resultSet.getString("patient_name"),
                        resultSet.getDate("appointment_date"),
                        resultSet.getString("doctor_name"),
                        resultSet.getString("status")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}