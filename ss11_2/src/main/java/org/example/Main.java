package org.example;

import entity.Medicine;
import repositoty.MedicineRepo;
import repositoty.MedicineRepoImpl;

import java.util.List;

public class Main {
    static void main() {
        MedicineRepo medicineRepo = new MedicineRepoImpl();
        List<Medicine> list = medicineRepo.getMedicine();

        System.out.println("Danh sách");
        for(Medicine medicine : list) System.out.println(medicine.toString());
    }
}
/*
* Con trỏ rs sau mỗi lần next() sẽ trỏ đến dòng tiếp theo trong bảng
* -> sử dụng if chỉ trỏ đến dòng tiếp theo, không trỏ hết dữ liệu trong bảng
* */