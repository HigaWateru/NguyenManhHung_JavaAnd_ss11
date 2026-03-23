package org.example;

import service.DoctorService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DoctorService service = new DoctorService();

        while (true) {
            System.out.println("\n________ MENU ________");
            System.out.println("1. Xem danh sách bác sĩ");
            System.out.println("2. Thêm bác sĩ");
            System.out.println("3. Thống kê chuyên khoa");
            System.out.println("4. Thoát");

            System.out.print("Chọn: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    service.showAll();
                    break;

                case 2:
                    try {
                        System.out.print("Tên: ");
                        String name = sc.nextLine();

                        System.out.print("Specialty ID: ");
                        int sid = sc.nextInt();

                        service.addDoctor(name, sid);
                    } catch (Exception e) {
                        System.out.println("Nhập sai định dạng!");
                        sc.nextLine();
                    }
                    break;

                case 3:
                    service.stats();
                    break;

                case 4:
                    System.out.println("Thoát...");
                    return;

                default:
                    System.out.println("Chọn sai!");
            }
        }
    }
}