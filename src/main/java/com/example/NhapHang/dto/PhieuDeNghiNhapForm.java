package com.example.NhapHang.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.ArrayList;
import java.util.List;

public class PhieuDeNghiNhapForm {

    private String maPDN;

    @NotBlank(message = "Vui long chon nhan vien lap phieu")
    private String maNVKho;

    @Valid
    @NotEmpty(message = "Phieu de nghi phai co it nhat mot dong")
    private List<ChiTietDeNghiForm> chiTietDeNghis = new ArrayList<>();

    public String getMaPDN() {
        return maPDN;
    }

    public void setMaPDN(String maPDN) {
        this.maPDN = maPDN;
    }

    public String getMaNVKho() {
        return maNVKho;
    }

    public void setMaNVKho(String maNVKho) {
        this.maNVKho = maNVKho;
    }

    public List<ChiTietDeNghiForm> getChiTietDeNghis() {
        return chiTietDeNghis;
    }

    public void setChiTietDeNghis(List<ChiTietDeNghiForm> chiTietDeNghis) {
        this.chiTietDeNghis = chiTietDeNghis;
    }
}
