package com.example.NhapHang.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "NhanVien")
public class NhanVien {

    @Id
    @Column(name = "MaNV", length = 20, nullable = false)
    private String maNV;

    @Column(name = "HoTen", nullable = false)
    private String hoTen;

    @Column(name = "ChucVu")
    private String chucVu;

    public NhanVien() {
    }

    public NhanVien(String maNV, String hoTen, String chucVu) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.chucVu = chucVu;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getChucVu() {
        return chucVu;
    }

    public void setChucVu(String chucVu) {
        this.chucVu = chucVu;
    }
}
