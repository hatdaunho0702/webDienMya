package com.example.NhapHang.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "ChiTietDeNghi")
public class ChiTietDeNghi {

    @EmbeddedId
    private ChiTietDeNghiId id = new ChiTietDeNghiId();

    @MapsId("maPDN")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaPDN")
    private PhieuDeNghiNhap phieuDeNghiNhap;

    @MapsId("maSP")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaSP")
    private SanPham sanPham;

    @Column(name = "SoLuongYeuCau", nullable = false)
    private Integer soLuongYeuCau;

    @Column(name = "GiaNhapDuKien", precision = 15, scale = 2)
    private BigDecimal giaNhapDuKien;

    public ChiTietDeNghiId getId() {
        return id;
    }

    public void setId(ChiTietDeNghiId id) {
        this.id = id;
    }

    public PhieuDeNghiNhap getPhieuDeNghiNhap() {
        return phieuDeNghiNhap;
    }

    public void setPhieuDeNghiNhap(PhieuDeNghiNhap phieuDeNghiNhap) {
        this.phieuDeNghiNhap = phieuDeNghiNhap;
    }

    public SanPham getSanPham() {
        return sanPham;
    }

    public void setSanPham(SanPham sanPham) {
        this.sanPham = sanPham;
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
