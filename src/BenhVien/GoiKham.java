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
public abstract class GoiKham{
    protected static int dem;
    protected int idGoi=++dem;
    protected LocalDate ngayDangKi;
    protected LocalDate ngayHetHan;
    protected BenhNhan bn;

    public GoiKham(LocalDate ngayDangKi, LocalDate ngayHetHan, BenhNhan bn) {
        this.ngayDangKi = ngayDangKi;
        this.ngayHetHan = ngayHetHan;
        this.bn = bn;
    }
    
    public abstract double tinhChiPhi();
    
    @Override
    public String toString(){
        return "Ma goi: "+this.idGoi+", Ngay dang ki: "+this.ngayDangKi+", Chi phi: "+this.tinhChiPhi();
    }
}
