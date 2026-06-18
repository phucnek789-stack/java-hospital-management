/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BenhVien;

import java.time.LocalDate;

/**
 *
 * @author Phupham
 */
public class GoiThang extends GoiKham{

    public GoiThang(LocalDate ngayDangKi, BenhNhan bn) {
        super(ngayDangKi, ngayDangKi.plusMonths(1), bn);
    }

    @Override
    public double tinhChiPhi() {
        if(ngayDangKi.getDayOfMonth()<10)
            return 900000;
        return 500000;
    }
    
}
