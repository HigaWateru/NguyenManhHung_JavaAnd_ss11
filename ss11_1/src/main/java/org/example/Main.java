package org.example;

import impl.PatientRepoImpl;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> list = new PatientRepoImpl().getPatients();
        System.out.println("Danh sách: ");
        for(String name : list) System.out.println(name);
    }
}

/*
* Rò rỉ kết nối do connection không đóng dẫn đến hết connection
* Database có giới hạn connection
*
* Lỗi link failure do server db đóng socket(timeout)
*
* Hệ thống bị delay khi Thread chờ connection nhưng không có -> giao diện đứng
*
* Hiệu năng giảm mạng do tạo nhiều connection, network tăng cao
* */