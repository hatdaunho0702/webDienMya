package com.example.NhapHang.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "SanPham")
public class SanPham {

    @Id
    @Column(name = "MaSP", length = 20, nullable = false)
    private String maSP;

    @Column(name = "TenSP", nullable = false)
    private String tenSP;

    @Column(name = "Loai")
    private String loai;

    @Column(name = "GiaBan", precision = 15, scale = 2)
    private BigDecimal giaBan;

    @Column(name = "SoLuongTon")
    private Integer soLuongTon;

    @Column(name = "ThoiHanBaoHanh")
    private Integer thoiHanBaoHanh;

    public SanPham() {
    }

    public SanPham(String maSP, String tenSP, String loai, BigDecimal giaBan, Integer soLuongTon, Integer thoiHanBaoHanh) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.loai = loai;
        this.giaBan = giaBan;
        this.soLuongTon = soLuongTon;
        this.thoiHanBaoHanh = thoiHanBaoHanh;
    }

    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public String getLoai() {
        return loai;
    }

    public void setLoai(String loai) {
        this.loai = loai;
    }

    public BigDecimal getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(BigDecimal giaBan) {
        this.giaBan = giaBan;
    }

    public Integer getSoLuongTon() {
        return soLuongTon;
    }

    public void setSoLuongTon(Integer soLuongTon) {
        this.soLuongTon = soLuongTon;
    }

    public Integer getThoiHanBaoHanh() {
        return thoiHanBaoHanh;
    }

    public void setThoiHanBaoHanh(Integer thoiHanBaoHanh) {
        this.thoiHanBaoHanh = thoiHanBaoHanh;
    }
}
