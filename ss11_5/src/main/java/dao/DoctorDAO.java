package dao;

import entity.Doctor;

public interface DoctorDAO {
    void getAll();
    void insert(Doctor doctor);
    void countBySpecialty();
}
