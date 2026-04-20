package com.example.NhapHang.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ChiTietHoaDonId implements Serializable {

    @Column(name = "MaHD", length = 20)
    private String maHD;

    @Column(name = "MaSP", length = 20)
    private String maSP;

    @Column(name = "SoIMEI", length = 50)
    private String soIMEI;

    public ChiTietHoaDonId() {
    }

    public ChiTietHoaDonId(String maHD, String maSP, String soIMEI) {
        this.maHD = maHD;
        this.maSP = maSP;
        this.soIMEI = soIMEI;
    }

    public String getMaHD() {
        return maHD;
    }

    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }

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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ChiTietHoaDonId that = (ChiTietHoaDonId) o;
        return Objects.equals(maHD, that.maHD)
            && Objects.equals(maSP, that.maSP)
            && Objects.equals(soIMEI, that.soIMEI);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maHD, maSP, soIMEI);
    }
}
