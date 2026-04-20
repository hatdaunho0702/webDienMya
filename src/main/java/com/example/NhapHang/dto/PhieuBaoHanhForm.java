package com.example.NhapHang.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

public class PhieuBaoHanhForm {

    @NotBlank(message = "Vui long nhap ma phieu bao hanh")
    private String maPBH;

    @NotBlank(message = "Vui long nhap ten khach hang")
    private String tenKhachHang;

    private String soDienThoai;

    @NotBlank(message = "Vui long chon san pham")
    private String maSP;

    @NotBlank(message = "Vui long nhap Serial/IMEI")
    private String soSerialImei;

    @NotNull(message = "Vui long nhap ngay mua")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate ngayMua;

    private String hoaDonTheBaoHanh;

    @NotBlank(message = "Vui long nhap mo ta loi")
    private String moTaLoi;

    private String tinhTrangMay;

    private String maNVXuLy;

    public String getMaPBH() {
        return maPBH;
    }

    public void setMaPBH(String maPBH) {
        this.maPBH = maPBH;
    }

    public String getTenKhachHang() {
        return tenKhachHang;
    }

    public void setTenKhachHang(String tenKhachHang) {
        this.tenKhachHang = tenKhachHang;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public String getSoSerialImei() {
        return soSerialImei;
    }

    public void setSoSerialImei(String soSerialImei) {
        this.soSerialImei = soSerialImei;
    }

    public LocalDate getNgayMua() {
        return ngayMua;
    }

    public void setNgayMua(LocalDate ngayMua) {
        this.ngayMua = ngayMua;
    }

    public String getHoaDonTheBaoHanh() {
        return hoaDonTheBaoHanh;
    }

    public void setHoaDonTheBaoHanh(String hoaDonTheBaoHanh) {
        this.hoaDonTheBaoHanh = hoaDonTheBaoHanh;
    }

    public String getMoTaLoi() {
        return moTaLoi;
    }

    public void setMoTaLoi(String moTaLoi) {
        this.moTaLoi = moTaLoi;
    }

    public String getTinhTrangMay() {
        return tinhTrangMay;
    }

    public void setTinhTrangMay(String tinhTrangMay) {
        this.tinhTrangMay = tinhTrangMay;
    }

    public String getMaNVXuLy() {
        return maNVXuLy;
    }

    public void setMaNVXuLy(String maNVXuLy) {
        this.maNVXuLy = maNVXuLy;
    }
}