package com.example.NhapHang.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ChiTietDeNghiId implements Serializable {

    @Column(name = "MaPDN", length = 20)
    private String maPDN;

    @Column(name = "MaSP", length = 20)
    private String maSP;

    public ChiTietDeNghiId() {
    }

    public ChiTietDeNghiId(String maPDN, String maSP) {
        this.maPDN = maPDN;
        this.maSP = maSP;
    }

    public String getMaPDN() {
        return maPDN;
    }

    public void setMaPDN(String maPDN) {
        this.maPDN = maPDN;
    }

    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ChiTietDeNghiId that = (ChiTietDeNghiId) o;
        return Objects.equals(maPDN, that.maPDN) && Objects.equals(maSP, that.maSP);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maPDN, maSP);
    }
}
