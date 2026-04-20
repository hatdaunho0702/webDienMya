package com.example.NhapHang.repository;

import com.example.NhapHang.model.PhieuDeNghiNhap;
import com.example.NhapHang.model.TrangThaiPhieuDeNghi;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhieuDeNghiNhapRepository extends JpaRepository<PhieuDeNghiNhap, String> {

    @Override
    @EntityGraph(attributePaths = {"nhanVienKho", "chiTietDeNghis", "chiTietDeNghis.sanPham"})
    List<PhieuDeNghiNhap> findAll();

    @EntityGraph(attributePaths = {"nhanVienKho", "chiTietDeNghis", "chiTietDeNghis.sanPham"})
    List<PhieuDeNghiNhap> findAllByOrderByNgayLapDesc();

    @EntityGraph(attributePaths = {"nhanVienKho", "chiTietDeNghis", "chiTietDeNghis.sanPham"})
    List<PhieuDeNghiNhap> findAllByTrangThaiOrderByNgayLapDesc(TrangThaiPhieuDeNghi trangThai);
}
