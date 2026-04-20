package com.example.NhapHang.model;

import java.io.Serializable;
import java.util.Objects;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class ChiTietPhieuNhapId implements Serializable {

    @Column(name = "MaPN", length = 20)
    private String maPN;

    @Column(name = "MaSP", length = 20)
    private String maSP;

    @Column(name = "SoIMEI", length = 50)
    private String soIMEI;

    public ChiTietPhieuNhapId() {
    }

    public ChiTietPhieuNhapId(String maPN, String maSP, String soIMEI) {
        this.maPN = maPN;
        this.maSP = maSP;
        this.soIMEI = soIMEI;
    }

    public String getMaPN() {
        return maPN;
    }

    public void setMaPN(String maPN) {
        this.maPN = maPN;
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
        ChiTietPhieuNhapId that = (ChiTietPhieuNhapId) o;
        return Objects.equals(maPN, that.maPN) && Objects.equals(maSP, that.maSP) && Objects.equals(soIMEI, that.soIMEI);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maPN, maSP, soIMEI);
    }
}
