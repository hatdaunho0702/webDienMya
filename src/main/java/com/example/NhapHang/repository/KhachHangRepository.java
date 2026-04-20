package com.example.NhapHang.repository;

import com.example.NhapHang.model.KhachHang;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KhachHangRepository extends JpaRepository<KhachHang, String> {

    Optional<KhachHang> findBySoDienThoai(String soDienThoai);
}
