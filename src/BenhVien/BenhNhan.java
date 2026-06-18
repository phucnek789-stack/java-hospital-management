/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BenhVien;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Phupham
 */
public class BenhNhan {
    private static int dem=1;
    private String id;
    private String hoTen;
    private LocalDate ngaySinh;
    private String noiLamViec;
    private List<GoiKham> gk = new ArrayList<>();

    public BenhNhan(String hoTen, LocalDate ngaySinh, String noiLamViec) {
        this.id = String.format("PAT%05d", dem++);
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.noiLamViec = noiLamViec;
    }

    public void dKgoi(GoiKham gk){
        this.gk.add(gk);
    }

    @Override
    public String toString() {
        return id+" - "+hoTen+" - "+ngaySinh+" - "+noiLamViec;
    }
    
    /**
     * @return the id
     */
    public String getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * @return the hoTen
     */
    public String getHoTen() {
        return hoTen;
    }

    /**
     * @param hoTen the hoTen to set
     */
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    /**
     * @return the ngaySinh
     */
    public LocalDate getNgaySinh() {
        return ngaySinh;
    }

    /**
     * @param ngaySinh the ngaySinh to set
     */
    public void setNgaySinh(LocalDate ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    /**
     * @return the noiLamViec
     */
    public String getNoiLamViec() {
        return noiLamViec;
    }

    /**
     * @param noiLamViec the noiLamViec to set
     */
    public void setNoiLamViec(String noiLamViec) {
        this.noiLamViec = noiLamViec;
    }

    /**
     * @return the gk
     */
    public List<GoiKham> getGk() {
        return gk;
    }

    /**
     * @param gk the gk to set
     */
    public void setGk(List<GoiKham> gk) {
        this.gk = gk;
    }
    
    
}
