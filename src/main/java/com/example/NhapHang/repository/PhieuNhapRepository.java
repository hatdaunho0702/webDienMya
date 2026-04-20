package com.example.NhapHang.repository;

import com.example.NhapHang.model.PhieuNhap;
import com.example.NhapHang.model.TrangThaiPhieuNhap;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhieuNhapRepository extends JpaRepository<PhieuNhap, String> {

    @Override
    @EntityGraph(attributePaths = {"nhaCungCap", "nhanVienQuanLy", "phieuDeNghiNhap", "chiTietPhieuNhaps", "chiTietPhieuNhaps.sanPham"})
    List<PhieuNhap> findAll();

    @EntityGraph(attributePaths = {"nhaCungCap", "nhanVienQuanLy", "phieuDeNghiNhap", "chiTietPhieuNhaps", "chiTietPhieuNhaps.sanPham"})
    List<PhieuNhap> findAllByOrderByNgayNhapDesc();

    @EntityGraph(attributePaths = {"nhaCungCap", "nhanVienQuanLy", "phieuDeNghiNhap", "chiTietPhieuNhaps", "chiTietPhieuNhaps.sanPham"})
    List<PhieuNhap> findAllByTrangThaiOrderByNgayNhapDesc(TrangThaiPhieuNhap trangThai);
}
