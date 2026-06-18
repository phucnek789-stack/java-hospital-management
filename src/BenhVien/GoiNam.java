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
public class GoiNam extends GoiKham{
    private boolean quyenUuTien;
    
    public GoiNam(LocalDate ngayDangKi, BenhNhan bn) {
        super(ngayDangKi, ngayDangKi.plusYears(1), bn);
        quyenUuTien=true;
    }

    @Override
    public double tinhChiPhi() {
        LocalDate moc=LocalDate.of(ngayDangKi.getYear(), 5, 1);
        if(ngayDangKi.isBefore(moc))
            return 3000000;
        return 1800000;
    }

    /**
     * @return the quyenUuTien
     */
    public boolean isQuyenUuTien() {
        return quyenUuTien;
    }

    /**
     * @param quyenUuTien the quyenUuTien to set
     */
    public void setQuyenUuTien(boolean quyenUuTien) {
        this.quyenUuTien = quyenUuTien;
    }
    
}
