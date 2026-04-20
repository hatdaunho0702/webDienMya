package com.example.NhapHang.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.ArrayList;
import java.util.List;

public class PhieuNhapForm {

    @NotBlank(message = "Vui long nhap ma phieu nhap")
    private String maPN;

    private String maPDN;

    @NotBlank(message = "Vui long chon nha cung cap")
    private String maNCC;

    @NotBlank(message = "Vui long chon quan ly duyet")
    private String maNVQuanLy;

    @Valid
    @NotEmpty(message = "Phieu nhap phai co it nhat mot dong chi tiet")
    private List<ChiTietPhieuNhapForm> chiTietPhieuNhaps = new ArrayList<>();

    public String getMaPN() {
        return maPN;
    }

    public void setMaPN(String maPN) {
        this.maPN = maPN;
    }

    public String getMaNCC() {
        return maNCC;
    }

    public void setMaNCC(String maNCC) {
        this.maNCC = maNCC;
    }

    public String getMaNVQuanLy() {
        return maNVQuanLy;
    }

    public void setMaNVQuanLy(String maNVQuanLy) {
        this.maNVQuanLy = maNVQuanLy;
    }

    public String getMaPDN() {
        return maPDN;
    }

    public void setMaPDN(String maPDN) {
        this.maPDN = maPDN;
    }

    public List<ChiTietPhieuNhapForm> getChiTietPhieuNhaps() {
        return chiTietPhieuNhaps;
    }

    public void setChiTietPhieuNhaps(List<ChiTietPhieuNhapForm> chiTietPhieuNhaps) {
        this.chiTietPhieuNhaps = chiTietPhieuNhaps;
    }
}
