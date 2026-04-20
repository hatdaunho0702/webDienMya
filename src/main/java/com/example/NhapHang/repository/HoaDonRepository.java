package com.example.NhapHang.repository;

import com.example.NhapHang.model.HoaDon;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HoaDonRepository extends JpaRepository<HoaDon, String> {

    @EntityGraph(attributePaths = {"khachHang", "nhanVien", "chiTietHoaDons", "chiTietHoaDons.sanPham"})
    Optional<HoaDon> findByMaHD(String maHD);
}
