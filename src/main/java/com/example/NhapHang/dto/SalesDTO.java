package com.example.NhapHang.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.ArrayList;
import java.util.List;

public class SalesDTO {

    @NotBlank(message = "Vui long nhap so dien thoai")
    private String soDienThoai;

    private String tenKhachHang;

    @NotBlank(message = "Vui long chon nhan vien")
    private String maNV;

    @Valid
    @NotEmpty(message = "Hoa don phai co it nhat mot san pham")
    private List<SalesLineItemDTO> lineItems = new ArrayList<>();

    private String generatedMaHD;

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    public String getTenKhachHang() {
        return tenKhachHang;
    }

    public void setTenKhachHang(String tenKhachHang) {
        this.tenKhachHang = tenKhachHang;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public List<SalesLineItemDTO> getLineItems() {
        return lineItems;
    }

    public void setLineItems(List<SalesLineItemDTO> lineItems) {
        this.lineItems = lineItems;
    }

    public String getGeneratedMaHD() {
        return generatedMaHD;
    }

    public void setGeneratedMaHD(String generatedMaHD) {
        this.generatedMaHD = generatedMaHD;
    }
}
