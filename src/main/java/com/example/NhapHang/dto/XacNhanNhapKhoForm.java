package com.example.NhapHang.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotEmpty;
import java.util.ArrayList;
import java.util.List;

public class XacNhanNhapKhoForm {

    @AssertTrue(message = "Can xac nhan doi chieu voi hoa don truoc khi nhap kho")
    private boolean khopVoiHoaDon;

    @Valid
    @NotEmpty(message = "Phieu nhap phai co it nhat mot dong chi tiet")
    private List<ChiTietPhieuNhapForm> chiTietPhieuNhaps = new ArrayList<>();

    public boolean isKhopVoiHoaDon() {
        return khopVoiHoaDon;
    }

    public void setKhopVoiHoaDon(boolean khopVoiHoaDon) {
        this.khopVoiHoaDon = khopVoiHoaDon;
    }

    public List<ChiTietPhieuNhapForm> getChiTietPhieuNhaps() {
        return chiTietPhieuNhaps;
    }

    public void setChiTietPhieuNhaps(List<ChiTietPhieuNhapForm> chiTietPhieuNhaps) {
        this.chiTietPhieuNhaps = chiTietPhieuNhaps;
    }
}
