package com.example.NhapHang.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class SalesLineItemDTO {

    @NotBlank(message = "Thieu ma san pham")
    private String maSP;

    @NotBlank(message = "Vui long chon IMEI")
    private String soIMEI;

    @NotNull(message = "Thieu so luong")
    @Min(value = 1, message = "So luong phai lon hon 0")
    private Integer soLuong;

    @NotNull(message = "Thieu don gia")
    @DecimalMin(value = "0", inclusive = false, message = "Don gia phai lon hon 0")
    private BigDecimal donGia;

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

    public Integer getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(Integer soLuong) {
        this.soLuong = soLuong;
    }

    public BigDecimal getDonGia() {
        return donGia;
    }

    public void setDonGia(BigDecimal donGia) {
        this.donGia = donGia;
    }
}
