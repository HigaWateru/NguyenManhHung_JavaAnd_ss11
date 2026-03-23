package org.example;

import entity.Appointment;
import repository.AppointmentRepo;

import java.sql.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        AppointmentRepo repo = new AppointmentRepo();

        repo.addAppointment(new Appointment("Nguyen Van A",
                Date.valueOf("2026-03-25"),
                "Dr. Tran Minh",
                "Scheduled"));

        Appointment appt = repo.getAppointmentById(1);
        if (appt != null) {
            appt.setStatus("Completed");
            repo.updateAppointment(appt);
        }
        repo.deleteAppointment(3);
        List<Appointment> list = repo.getAllAppointments();
        for (Appointment a : list) System.out.println(a.getId() + " | " + a.getPatientName() + " | " + a.getAppointmentDate() + " | " + a.getDoctorName() + " | " + a.getStatus());
    }
}