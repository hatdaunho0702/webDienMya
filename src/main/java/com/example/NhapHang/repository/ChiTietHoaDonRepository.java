package com.example.NhapHang.repository;

import com.example.NhapHang.model.ChiTietHoaDon;
import com.example.NhapHang.model.ChiTietHoaDonId;
import com.example.NhapHang.model.TrangThaiHoaDon;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChiTietHoaDonRepository extends JpaRepository<ChiTietHoaDon, ChiTietHoaDonId> {

    List<ChiTietHoaDon> findAllByHoaDon_MaHD(String maHD);

    @EntityGraph(attributePaths = {"hoaDon", "hoaDon.khachHang", "sanPham"})
    List<ChiTietHoaDon> findAllById_SoIMEIIgnoreCaseAndHoaDon_TrangThaiOrderByHoaDon_NgayThanhToanDesc(
        String soIMEI,
        TrangThaiHoaDon trangThai
    );
}
