package com.example.NhapHang.service;

import com.example.NhapHang.model.SanPham;
import com.example.NhapHang.repository.SanPhamRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class SanPhamService {

    private final SanPhamRepository sanPhamRepository;

    public SanPhamService(SanPhamRepository sanPhamRepository) {
        this.sanPhamRepository = sanPhamRepository;
    }

    public List<SanPham> findAll() {
        return sanPhamRepository.findAll();
    }

    public SanPham getById(String maSP) {
        return sanPhamRepository.findById(maSP)
            .orElseThrow(() -> new IllegalArgumentException("Khong tim thay san pham voi ma=" + maSP));
    }

    @Transactional
    public void increaseStock(String maSP, int soLuong) {
        SanPham sanPham = getById(maSP);
        Integer tonKhoHienTai = sanPham.getSoLuongTon() == null ? 0 : sanPham.getSoLuongTon();
        sanPham.setSoLuongTon(tonKhoHienTai + soLuong);
    }
}
