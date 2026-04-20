package com.example.NhapHang.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "PhieuBaoHanh")
public class PhieuBaoHanh {

    @Id
    @Column(name = "MaPBH", length = 20, nullable = false)
    private String maPBH;

    @Column(name = "TenKhachHang", nullable = false)
    private String tenKhachHang;

    @Column(name = "SoDienThoai", length = 20)
    private String soDienThoai;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaSP", nullable = false)
    private SanPham sanPham;

    @Column(name = "SoSerialImei", nullable = false, length = 100)
    private String soSerialImei;

    @Column(name = "NgayMua", nullable = false)
    private LocalDate ngayMua;

    @Column(name = "HoaDonTheBaoHanh", length = 255)
    private String hoaDonTheBaoHanh;

    @Column(name = "MoTaLoi", nullable = false, columnDefinition = "TEXT")
    private String moTaLoi;

    @Column(name = "TinhTrangMay", columnDefinition = "TEXT")
    private String tinhTrangMay;

    @Enumerated(EnumType.STRING)
    @Column(name = "TrangThai", length = 40, nullable = false)
    private TrangThaiPhieuBaoHanh trangThai;

    @Enumerated(EnumType.STRING)
    @Column(name = "TienDoXuLy", length = 40, nullable = false)
    private BuocXuLyPhieuBaoHanh tienDoXuLy;

    @Column(name = "GhiChuNoiBo", columnDefinition = "TEXT")
    private String ghiChuNoiBo;

    @Column(name = "NgayTiepNhan", nullable = false)
    private LocalDateTime ngayTiepNhan;

    @Column(name = "NgayHenTra")
    private LocalDate ngayHenTra;

    @Column(name = "NgayCapNhat")
    private LocalDateTime ngayCapNhat;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaNV_XuLy")
    private NhanVien nhanVienXuLy;

    public PhieuBaoHanh() {
    }

    public String getMaPBH() {
        return maPBH;
    }

    public void setMaPBH(String maPBH) {
        this.maPBH = maPBH;
    }

    public String getTenKhachHang() {
        return tenKhachHang;
    }

    public void setTenKhachHang(String tenKhachHang) {
        this.tenKhachHang = tenKhachHang;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    public SanPham getSanPham() {
        return sanPham;
    }

    public void setSanPham(SanPham sanPham) {
        this.sanPham = sanPham;
    }

    public String getSoSerialImei() {
        return soSerialImei;
    }

    public void setSoSerialImei(String soSerialImei) {
        this.soSerialImei = soSerialImei;
    }

    public LocalDate getNgayMua() {
        return ngayMua;
    }

    public void setNgayMua(LocalDate ngayMua) {
        this.ngayMua = ngayMua;
    }

    public String getHoaDonTheBaoHanh() {
        return hoaDonTheBaoHanh;
    }

    public void setHoaDonTheBaoHanh(String hoaDonTheBaoHanh) {
        this.hoaDonTheBaoHanh = hoaDonTheBaoHanh;
    }

    public String getMoTaLoi() {
        return moTaLoi;
    }

    public void setMoTaLoi(String moTaLoi) {
        this.moTaLoi = moTaLoi;
    }

    public String getTinhTrangMay() {
        return tinhTrangMay;
    }

    public void setTinhTrangMay(String tinhTrangMay) {
        this.tinhTrangMay = tinhTrangMay;
    }

    public TrangThaiPhieuBaoHanh getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(TrangThaiPhieuBaoHanh trangThai) {
        this.trangThai = trangThai;
    }

    public BuocXuLyPhieuBaoHanh getTienDoXuLy() {
        return tienDoXuLy;
    }

    public void setTienDoXuLy(BuocXuLyPhieuBaoHanh tienDoXuLy) {
        this.tienDoXuLy = tienDoXuLy;
    }

    public String getGhiChuNoiBo() {
        return ghiChuNoiBo;
    }

    public void setGhiChuNoiBo(String ghiChuNoiBo) {
        this.ghiChuNoiBo = ghiChuNoiBo;
    }

    public LocalDateTime getNgayTiepNhan() {
        return ngayTiepNhan;
    }

    public void setNgayTiepNhan(LocalDateTime ngayTiepNhan) {
        this.ngayTiepNhan = ngayTiepNhan;
    }

    public LocalDate getNgayHenTra() {
        return ngayHenTra;
    }

    public void setNgayHenTra(LocalDate ngayHenTra) {
        this.ngayHenTra = ngayHenTra;
    }

    public LocalDateTime getNgayCapNhat() {
        return ngayCapNhat;
    }

    public void setNgayCapNhat(LocalDateTime ngayCapNhat) {
        this.ngayCapNhat = ngayCapNhat;
    }

    public NhanVien getNhanVienXuLy() {
        return nhanVienXuLy;
    }

    public void setNhanVienXuLy(NhanVien nhanVienXuLy) {
        this.nhanVienXuLy = nhanVienXuLy;
    }

    @Transient
    public LocalDate getHanBaoHanhDen() {
        if (ngayMua == null || sanPham == null || sanPham.getThoiHanBaoHanh() == null) {
            return null;
        }
        return ngayMua.plusMonths(sanPham.getThoiHanBaoHanh());
    }

    @Transient
    public boolean isConBaoHanh() {
        LocalDate hanDen = getHanBaoHanhDen();
        return hanDen != null && !LocalDate.now().isAfter(hanDen);
    }
}