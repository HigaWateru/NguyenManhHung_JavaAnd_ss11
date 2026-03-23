package org.example;

import entity.Bed;
import repository.BedRepoImpl;

import java.util.List;

public class Main {
    static void main() {
        BedRepoImpl bedRepo = new BedRepoImpl();
        bedRepo.update(1);

        List<Bed> list = bedRepo.getBeds();
        System.out.println("Danh sách");
        for(Bed bed : list) System.out.println("ID: " + bed.getBed_id() + " | status: " + bed.getStatus());
    }
}
/*
* executeUpdate() trả về > 0 nếu có dòng thay đổi
*                        = 0 nếu không có dòng nào ảnh hưởng (đồng nghĩa ID không tồn tại)
* */
