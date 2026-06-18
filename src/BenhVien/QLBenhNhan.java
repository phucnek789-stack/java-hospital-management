/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BenhVien;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Phupham
 */
public class QLBenhNhan {
    private List<BenhNhan> ds = new ArrayList<>();

    //1)PT them benh nhan vo ds
    public void themBN(BenhNhan bn){
        this.ds.add(bn);
    }
    //PT hien thi ds benh nhan sinh vao thang 6
    public void hienThiBNSinhT6() {
        System.out.println("Danh sach benh nhan sinh thang 6:");
        this.ds.forEach(bn -> {
            if (bn.getNgaySinh().getMonthValue()== 6) {
                System.out.println(bn);
            }
        });
    }
    
    //2)PT tim benh nhan theo ma
    public BenhNhan timBNTheoMa(String id){
        return this.ds.stream().
                filter(bn->bn.getId().equals(id)).
                findFirst().
                orElse(null);
    }
    public void hienThiBNTheoMa(String id) {
        BenhNhan bn = timBNTheoMa(id);
        if (bn != null)
            System.out.println(bn);
        else
            System.out.println("Khong tim thay benh nhan!");
    }

    
    //3)PT cho phep benh nhan dang ki goi kham
    public void dKGoiKham(String id, GoiKham goi){
        BenhNhan bn = timBNTheoMa(id);
        if(bn!=null)
            bn.dKgoi(goi);
        else
            System.out.println("Khong tim thay benh nhan!");
    }
    
    //4)PT hien thi ds cac goi kham cua 1 benh nhan
    public void hienThiGKCuaBN(String id){
        BenhNhan bn = timBNTheoMa(id);
        if(bn!=null){
            System.out.println("Cac goi kham cua benh nhan "+id);
            bn.getGk().forEach(System.out::println);
        }
    }
    
    //5)PT sap xep benh nhan theo ma
    public void sapXep(){
        this.ds.sort((BenhNhan bn1, BenhNhan bn2) -> bn2.getId().compareTo(bn1.getId()));
    }
    
    //PT hien thi ds benh nhan
    public void hienThiDS() {
        ds.forEach(System.out::println);
    }

    
    /**
     * @return the ds
     */
    public List<BenhNhan> getDs() {
        return ds;
    }

    /**
     * @param ds the ds to set
     */
    public void setDs(List<BenhNhan> ds) {
        this.ds = ds;
    }
}
