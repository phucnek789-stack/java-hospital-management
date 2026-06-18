/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package benhvien;

import BenhVien.BenhNhan;
import BenhVien.GoiThang;
import BenhVien.QLBenhNhan;
import java.time.LocalDate;
import java.time.Month;

/**
 *
 * @author Phupham
 */
public class main {
    public static void main(String[] args) {
        QLBenhNhan qlbn = new QLBenhNhan();
        
        BenhNhan bn1 = new BenhNhan("Pham Ngoc Huy Phuc", LocalDate.of(2006, Month.APRIL, 4), "OU");
        BenhNhan bn2 = new BenhNhan("Nguyen Phuong Linh", LocalDate.of(2004, 6, 27), "UTH");
        BenhNhan bn3 = new BenhNhan("Nguyen Ngoc Hoang", LocalDate.of(2007, 6, 1), "DHTT");
        
        qlbn.themBN(bn1);
        qlbn.themBN(bn2);
        qlbn.themBN(bn3);
        
        System.out.println("=====HIEN THI DS BENH NHAN SINH THANG 6=====");
        qlbn.hienThiBNSinhT6();
        
        System.out.println("=====TIM BENH NHAN THEO MA=====");
        qlbn.timBNTheoMa(bn1.getId());
        qlbn.hienThiBNTheoMa(bn1.getId());
        
        System.out.println("=====DANG KI GOI KHAM=====");
        qlbn.dKGoiKham(bn1.getId(), new GoiThang(LocalDate.of(2025, Month.DECEMBER, 22), bn1));
        qlbn.hienThiGKCuaBN(bn1.getId());
        
        System.out.println("=====DS SAU KHI DA SAP XEP=====");
        qlbn.sapXep();
        qlbn.hienThiDS();
    }
    
}
