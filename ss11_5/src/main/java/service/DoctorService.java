package service;

import dao.DoctorDAO;
import dao.DoctorDAOImpl;
import entity.Doctor;

public class DoctorService {
    private DoctorDAO dao = new DoctorDAOImpl();

    public void showAll() {
        dao.getAll();
    }

    public void addDoctor(String name, int specialtyId) {
        if (name.trim().isEmpty()) {
            System.out.println("Tên không được rỗng!");
            return;
        }
        dao.insert(new Doctor(name, specialtyId));
    }

    public void stats() {
        dao.countBySpecialty();
    }
}