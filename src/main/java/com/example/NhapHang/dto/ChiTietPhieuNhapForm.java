package com.example.NhapHang.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public class ChiTietPhieuNhapForm {

    private String maSP;

    private String soIMEI;

    @NotNull(message = "Vui long nhap so luong")
    @Positive(message = "So luong phai lon hon 0")
    private Integer soLuongThucNhap;

    @NotNull(message = "Vui long nhap gia nhap")
    @DecimalMin(value = "0.0", inclusive = true, message = "Gia nhap khong duoc am")
    private BigDecimal giaNhapThucTe;

    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public String getSoIMEI() {
        return soIMEI;
    }

    public void setSoIMEI(String soIMEI) {
        this.soIMEI = soIMEI;
    }

    public Integer getSoLuongThucNhap() {
        return soLuongThucNhap;
    }

    public void setSoLuongThucNhap(Integer soLuongThucNhap) {
        this.soLuongThucNhap = soLuongThucNhap;
    }

    public BigDecimal getGiaNhapThucTe() {
        return giaNhapThucTe;
    }

    public void setGiaNhapThucTe(BigDecimal giaNhapThucTe) {
        this.giaNhapThucTe = giaNhapThucTe;
    }
}
