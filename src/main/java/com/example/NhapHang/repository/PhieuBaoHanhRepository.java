package com.example.NhapHang.repository;

import com.example.NhapHang.model.PhieuBaoHanh;
import com.example.NhapHang.model.TrangThaiPhieuBaoHanh;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhieuBaoHanhRepository extends JpaRepository<PhieuBaoHanh, String> {

    @Override
    @EntityGraph(attributePaths = {"sanPham", "nhanVienXuLy"})
    List<PhieuBaoHanh> findAll();

    @EntityGraph(attributePaths = {"sanPham", "nhanVienXuLy"})
    List<PhieuBaoHanh> findAllByOrderByNgayTiepNhanDesc();

    @EntityGraph(attributePaths = {"sanPham", "nhanVienXuLy"})
    List<PhieuBaoHanh> findAllByTrangThaiOrderByNgayTiepNhanDesc(TrangThaiPhieuBaoHanh trangThai);

    boolean existsBySoSerialImeiIgnoreCase(String soSerialImei);
}