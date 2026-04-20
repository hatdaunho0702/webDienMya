package com.example.NhapHang.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "PhieuNhap")
public class PhieuNhap {

    @Id
    @Column(name = "MaPN", length = 20, nullable = false)
    private String maPN;

    @Column(name = "NgayNhap")
    private LocalDateTime ngayNhap;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaNCC")
    private NhaCungCap nhaCungCap;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaNV_QuanLy")
    private NhanVien nhanVienQuanLy;

    @Enumerated(EnumType.STRING)
    @Column(name = "TrangThai", length = 30, nullable = false)
    private TrangThaiPhieuNhap trangThai;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaPDN")
    private PhieuDeNghiNhap phieuDeNghiNhap;

    @Column(name = "TongTienThucTe", precision = 15, scale = 2)
    private BigDecimal tongTienThucTe;

    @OneToMany(mappedBy = "phieuNhap")
    private List<ChiTietPhieuNhap> chiTietPhieuNhaps = new ArrayList<>();

    public PhieuNhap() {
    }

    public PhieuNhap(
        String maPN,
        LocalDateTime ngayNhap,
        NhaCungCap nhaCungCap,
        NhanVien nhanVienQuanLy,
        TrangThaiPhieuNhap trangThai,
        PhieuDeNghiNhap phieuDeNghiNhap,
        BigDecimal tongTienThucTe
    ) {
        this.maPN = maPN;
        this.ngayNhap = ngayNhap;
        this.nhaCungCap = nhaCungCap;
        this.nhanVienQuanLy = nhanVienQuanLy;
        this.trangThai = trangThai;
        this.phieuDeNghiNhap = phieuDeNghiNhap;
        this.tongTienThucTe = tongTienThucTe;
    }

    public String getMaPN() {
        return maPN;
    }

    public void setMaPN(String maPN) {
        this.maPN = maPN;
    }

    public LocalDateTime getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(LocalDateTime ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public NhaCungCap getNhaCungCap() {
        return nhaCungCap;
    }

    public void setNhaCungCap(NhaCungCap nhaCungCap) {
        this.nhaCungCap = nhaCungCap;
    }

    public NhanVien getNhanVienQuanLy() {
        return nhanVienQuanLy;
    }

    public void setNhanVienQuanLy(NhanVien nhanVienQuanLy) {
        this.nhanVienQuanLy = nhanVienQuanLy;
    }

    public TrangThaiPhieuNhap getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(TrangThaiPhieuNhap trangThai) {
        this.trangThai = trangThai;
    }

    public PhieuDeNghiNhap getPhieuDeNghiNhap() {
        return phieuDeNghiNhap;
    }

    public void setPhieuDeNghiNhap(PhieuDeNghiNhap phieuDeNghiNhap) {
        this.phieuDeNghiNhap = phieuDeNghiNhap;
    }

    public BigDecimal getTongTienThucTe() {
        return tongTienThucTe;
    }

    public void setTongTienThucTe(BigDecimal tongTienThucTe) {
        this.tongTienThucTe = tongTienThucTe;
    }

    public List<ChiTietPhieuNhap> getChiTietPhieuNhaps() {
        return chiTietPhieuNhaps;
    }

    public void setChiTietPhieuNhaps(List<ChiTietPhieuNhap> chiTietPhieuNhaps) {
        this.chiTietPhieuNhaps = chiTietPhieuNhaps;
    }
}
