package com.example.NhapHang.service;

import com.example.NhapHang.dto.ChiTietDeNghiForm;
import com.example.NhapHang.dto.PhieuDeNghiNhapForm;
import com.example.NhapHang.model.ChiTietDeNghi;
import com.example.NhapHang.model.ChiTietDeNghiId;
import com.example.NhapHang.model.NhanVien;
import com.example.NhapHang.model.PhieuDeNghiNhap;
import com.example.NhapHang.model.SanPham;
import com.example.NhapHang.model.TrangThaiPhieuDeNghi;
import com.example.NhapHang.repository.ChiTietDeNghiRepository;
import com.example.NhapHang.repository.PhieuDeNghiNhapRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class PhieuDeNghiNhapService {

    private final PhieuDeNghiNhapRepository phieuDeNghiNhapRepository;
    private final ChiTietDeNghiRepository chiTietDeNghiRepository;
    private final NhanVienService nhanVienService;
    private final SanPhamService sanPhamService;

    public PhieuDeNghiNhapService(
        PhieuDeNghiNhapRepository phieuDeNghiNhapRepository,
        ChiTietDeNghiRepository chiTietDeNghiRepository,
        NhanVienService nhanVienService,
        SanPhamService sanPhamService
    ) {
        this.phieuDeNghiNhapRepository = phieuDeNghiNhapRepository;
        this.chiTietDeNghiRepository = chiTietDeNghiRepository;
        this.nhanVienService = nhanVienService;
        this.sanPhamService = sanPhamService;
    }

    public List<PhieuDeNghiNhap> findAll() {
        return phieuDeNghiNhapRepository.findAllByOrderByNgayLapDesc();
    }

    public PhieuDeNghiNhap getById(String maPDN) {
        return phieuDeNghiNhapRepository.findById(maPDN)
            .orElseThrow(() -> new IllegalArgumentException("Khong tim thay phieu de nghi voi ma=" + maPDN));
    }

    @Transactional
    public PhieuDeNghiNhap taoPhieuDeNghi(PhieuDeNghiNhapForm form) {
        NhanVien nhanVienKho = nhanVienService.getById(form.getMaNVKho());
        String maPDN = (form.getMaPDN() == null || form.getMaPDN().isBlank())
            ? "PDN" + System.currentTimeMillis()
            : form.getMaPDN();

        PhieuDeNghiNhap phieu = new PhieuDeNghiNhap();
        phieu.setMaPDN(maPDN);
        phieu.setNgayLap(LocalDateTime.now());
        phieu.setNhanVienKho(nhanVienKho);
        phieu.setTrangThai(TrangThaiPhieuDeNghi.CHO_DUYET);
        phieu.setTongTienDuKien(BigDecimal.ZERO);
        phieuDeNghiNhapRepository.save(phieu);

        List<ChiTietDeNghi> chiTietDeNghis = new ArrayList<>();
        BigDecimal tongTienDuKien = BigDecimal.ZERO;

        for (ChiTietDeNghiForm chiTietForm : form.getChiTietDeNghis()) {
            if (chiTietForm.getMaSP() == null || chiTietForm.getMaSP().isBlank()) {
                continue;
            }
            SanPham sanPham = sanPhamService.getById(chiTietForm.getMaSP());
            int soLuong = chiTietForm.getSoLuongYeuCau() == null ? 0 : chiTietForm.getSoLuongYeuCau();
            BigDecimal giaDuKien = chiTietForm.getGiaNhapDuKien() == null ? BigDecimal.ZERO : chiTietForm.getGiaNhapDuKien();

            ChiTietDeNghi chiTiet = new ChiTietDeNghi();
            chiTiet.setId(new ChiTietDeNghiId(maPDN, sanPham.getMaSP()));
            chiTiet.setPhieuDeNghiNhap(phieu);
            chiTiet.setSanPham(sanPham);
            chiTiet.setSoLuongYeuCau(soLuong);
            chiTiet.setGiaNhapDuKien(giaDuKien);
            chiTietDeNghis.add(chiTiet);

            tongTienDuKien = tongTienDuKien.add(giaDuKien.multiply(BigDecimal.valueOf(soLuong)));
        }

        chiTietDeNghiRepository.saveAll(chiTietDeNghis);
        phieu.setTongTienDuKien(tongTienDuKien);
        return phieu;
    }

    @Transactional
    public void tuChoiPhieu(String maPDN) {
        PhieuDeNghiNhap phieu = getById(maPDN);
        if (phieu.getTrangThai() != TrangThaiPhieuDeNghi.CHO_DUYET) {
            throw new IllegalStateException("Chi phep tu choi phieu dang cho duyet");
        }
        phieu.setTrangThai(TrangThaiPhieuDeNghi.TU_CHOI);
    }

    @Transactional
    public PhieuDeNghiNhap duyetPhieu(String maPDN) {
        PhieuDeNghiNhap phieu = getById(maPDN);
        if (phieu.getTrangThai() != TrangThaiPhieuDeNghi.CHO_DUYET) {
            throw new IllegalStateException("Chi phep duyet phieu dang cho duyet");
        }
        phieu.setTrangThai(TrangThaiPhieuDeNghi.DA_DUYET);
        return phieu;
    }
}
