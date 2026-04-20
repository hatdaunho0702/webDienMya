package com.example.NhapHang.service;

import com.example.NhapHang.model.SanPham;
import com.example.NhapHang.repository.SanPhamRepository;
import java.util.List;
import org.springframework.data.domain.PageRequest;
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

    public List<SanPham> searchForPos(String keyword) {
        String normalizedKeyword = keyword == null ? "" : keyword.trim();
        return sanPhamRepository.searchForPos(normalizedKeyword, PageRequest.of(0, 20));
    }

    public List<SanPham> findSimilarProducts(String maSP) {
        SanPham source = getById(maSP);
        if (source.getLoai() != null && !source.getLoai().isBlank()) {
            List<SanPham> byCategory = sanPhamRepository.findTop8ByLoaiIgnoreCaseAndMaSPNotAndSoLuongTonGreaterThanOrderByTenSPAsc(
                source.getLoai(),
                maSP,
                0
            );
            if (!byCategory.isEmpty()) {
                return byCategory;
            }
        }
        return sanPhamRepository.findTop8ByMaSPNotAndSoLuongTonGreaterThanOrderByTenSPAsc(maSP, 0);
    }

    @Transactional
    public void increaseStock(String maSP, int soLuong) {
        SanPham sanPham = getById(maSP);
        Integer tonKhoHienTai = sanPham.getSoLuongTon() == null ? 0 : sanPham.getSoLuongTon();
        sanPham.setSoLuongTon(tonKhoHienTai + soLuong);
    }

    @Transactional
    public void decreaseStock(String maSP, int soLuong) {
        SanPham sanPham = getById(maSP);
        Integer tonKhoHienTai = sanPham.getSoLuongTon() == null ? 0 : sanPham.getSoLuongTon();
        if (soLuong <= 0) {
            throw new IllegalArgumentException("So luong tru kho phai lon hon 0");
        }
        if (tonKhoHienTai < soLuong) {
            throw new IllegalStateException("Ton kho khong du cho san pham " + sanPham.getMaSP());
        }
        sanPham.setSoLuongTon(tonKhoHienTai - soLuong);
    }
}
