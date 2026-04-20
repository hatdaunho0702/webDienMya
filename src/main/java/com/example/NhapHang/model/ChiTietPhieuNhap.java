package com.example.NhapHang.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "ChiTietPhieuNhap")
public class ChiTietPhieuNhap {

    @EmbeddedId
    private ChiTietPhieuNhapId id = new ChiTietPhieuNhapId();

    @MapsId("maPN")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaPN")
    private PhieuNhap phieuNhap;

    @MapsId("maSP")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaSP")
    private SanPham sanPham;

    @Column(name = "SoLuongThucNhap", nullable = false)
    private Integer soLuongThucNhap;

    @Column(name = "GiaNhapThucTe", precision = 15, scale = 2)
    private BigDecimal giaNhapThucTe;

    public ChiTietPhieuNhap() {
    }

    public ChiTietPhieuNhap(ChiTietPhieuNhapId id, PhieuNhap phieuNhap, SanPham sanPham, Integer soLuongThucNhap, BigDecimal giaNhapThucTe) {
        this.id = id;
        this.phieuNhap = phieuNhap;
        this.sanPham = sanPham;
        this.soLuongThucNhap = soLuongThucNhap;
        this.giaNhapThucTe = giaNhapThucTe;
    }

    public ChiTietPhieuNhapId getId() {
        return id;
    }

    public void setId(ChiTietPhieuNhapId id) {
        this.id = id;
    }

    public PhieuNhap getPhieuNhap() {
        return phieuNhap;
    }

    public void setPhieuNhap(PhieuNhap phieuNhap) {
        this.phieuNhap = phieuNhap;
    }

    public SanPham getSanPham() {
        return sanPham;
    }

    public void setSanPham(SanPham sanPham) {
        this.sanPham = sanPham;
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
