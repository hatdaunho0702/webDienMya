package com.example.NhapHang.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public class ChiTietDeNghiForm {

    @NotBlank(message = "Vui long chon san pham")
    private String maSP;

    @NotNull(message = "So luong yeu cau la bat buoc")
    @Positive(message = "So luong yeu cau phai lon hon 0")
    private Integer soLuongYeuCau;

    @NotNull(message = "Gia nhap du kien la bat buoc")
    @DecimalMin(value = "0.0", inclusive = true, message = "Gia nhap du kien khong duoc am")
    private BigDecimal giaNhapDuKien;

    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public Integer getSoLuongYeuCau() {
        return soLuongYeuCau;
    }

    public void setSoLuongYeuCau(Integer soLuongYeuCau) {
        this.soLuongYeuCau = soLuongYeuCau;
    }

    public BigDecimal getGiaNhapDuKien() {
        return giaNhapDuKien;
    }

    public void setGiaNhapDuKien(BigDecimal giaNhapDuKien) {
        this.giaNhapDuKien = giaNhapDuKien;
    }
}
