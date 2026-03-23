package org.example;

import repository.PatientRepo;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {
    static void main() {
        PatientRepo patientRepo = new PatientRepo();
        ResultSet resultSet = patientRepo.search("nguyenvana");

        try {
            while (resultSet.next()) {
                System.out.println(resultSet.getString("full_name"));
            }
            resultSet.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
/*
* Do '1' = '1' (luôn đúng)
* -> Kết quả trả về toàn bộ bảng
* */