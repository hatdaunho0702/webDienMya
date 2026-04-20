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
@Table(name = "PhieuDeNghiNhap")
public class PhieuDeNghiNhap {

    @Id
    @Column(name = "MaPDN", length = 20, nullable = false)
    private String maPDN;

    @Column(name = "NgayLap")
    private LocalDateTime ngayLap;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaNV_Kho")
    private NhanVien nhanVienKho;

    @Enumerated(EnumType.STRING)
    @Column(name = "TrangThai", length = 30, nullable = false)
    private TrangThaiPhieuDeNghi trangThai;

    @Column(name = "TongTienDuKien", precision = 15, scale = 2)
    private BigDecimal tongTienDuKien;

    @OneToMany(mappedBy = "phieuDeNghiNhap")
    private List<ChiTietDeNghi> chiTietDeNghis = new ArrayList<>();

    public String getMaPDN() {
        return maPDN;
    }

    public void setMaPDN(String maPDN) {
        this.maPDN = maPDN;
    }

    public LocalDateTime getNgayLap() {
        return ngayLap;
    }

    public void setNgayLap(LocalDateTime ngayLap) {
        this.ngayLap = ngayLap;
    }

    public NhanVien getNhanVienKho() {
        return nhanVienKho;
    }

    public void setNhanVienKho(NhanVien nhanVienKho) {
        this.nhanVienKho = nhanVienKho;
    }

    public TrangThaiPhieuDeNghi getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(TrangThaiPhieuDeNghi trangThai) {
        this.trangThai = trangThai;
    }

    public BigDecimal getTongTienDuKien() {
        return tongTienDuKien;
    }

    public void setTongTienDuKien(BigDecimal tongTienDuKien) {
        this.tongTienDuKien = tongTienDuKien;
    }

    public List<ChiTietDeNghi> getChiTietDeNghis() {
        return chiTietDeNghis;
    }

    public void setChiTietDeNghis(List<ChiTietDeNghi> chiTietDeNghis) {
        this.chiTietDeNghis = chiTietDeNghis;
    }
}
