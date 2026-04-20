package com.example.NhapHang.service;

import com.example.NhapHang.dto.ChiTietPhieuNhapForm;
import com.example.NhapHang.dto.PhieuNhapForm;
import com.example.NhapHang.dto.XacNhanNhapKhoForm;
import com.example.NhapHang.model.ChiTietPhieuNhap;
import com.example.NhapHang.model.ChiTietPhieuNhapId;
import com.example.NhapHang.model.NhaCungCap;
import com.example.NhapHang.model.NhanVien;
import com.example.NhapHang.model.PhieuDeNghiNhap;
import com.example.NhapHang.model.PhieuNhap;
import com.example.NhapHang.model.SanPham;
import com.example.NhapHang.model.TrangThaiPhieuDeNghi;
import com.example.NhapHang.model.TrangThaiPhieuNhap;
import com.example.NhapHang.repository.ChiTietPhieuNhapRepository;
import com.example.NhapHang.repository.PhieuNhapRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class PhieuNhapService {

    private final PhieuNhapRepository phieuNhapRepository;
    private final ChiTietPhieuNhapRepository chiTietPhieuNhapRepository;
    private final NhaCungCapService nhaCungCapService;
    private final NhanVienService nhanVienService;
    private final SanPhamService sanPhamService;
    private final PhieuDeNghiNhapService phieuDeNghiNhapService;

    public PhieuNhapService(
        PhieuNhapRepository phieuNhapRepository,
        ChiTietPhieuNhapRepository chiTietPhieuNhapRepository,
        NhaCungCapService nhaCungCapService,
        NhanVienService nhanVienService,
        SanPhamService sanPhamService,
        PhieuDeNghiNhapService phieuDeNghiNhapService
    ) {
        this.phieuNhapRepository = phieuNhapRepository;
        this.chiTietPhieuNhapRepository = chiTietPhieuNhapRepository;
        this.nhaCungCapService = nhaCungCapService;
        this.nhanVienService = nhanVienService;
        this.sanPhamService = sanPhamService;
        this.phieuDeNghiNhapService = phieuDeNghiNhapService;
    }

    public List<PhieuNhap> findAll() {
        return phieuNhapRepository.findAllByOrderByNgayNhapDesc();
    }

    public List<PhieuNhap> findChoNhapKho() {
        return phieuNhapRepository.findAllByTrangThaiOrderByNgayNhapDesc(TrangThaiPhieuNhap.CHO_NHAP_KHO);
    }

    public PhieuNhap getById(String maPN) {
        return phieuNhapRepository.findById(maPN)
            .orElseThrow(() -> new IllegalArgumentException("Khong tim thay phieu nhap voi ma=" + maPN));
    }

    @Transactional
    public PhieuNhap taoTuPhieuDeNghi(PhieuNhapForm form) {
        NhaCungCap nhaCungCap = nhaCungCapService.getById(form.getMaNCC());
        NhanVien nhanVienQuanLy = nhanVienService.getById(form.getMaNVQuanLy());
        PhieuDeNghiNhap phieuDeNghiNhap = phieuDeNghiNhapService.getById(form.getMaPDN());

        if (phieuDeNghiNhap.getTrangThai() != TrangThaiPhieuDeNghi.DA_DUYET) {
            throw new IllegalStateException("Chi co the tao phieu nhap tu phieu de nghi da duyet");
        }

        PhieuNhap phieuNhap = new PhieuNhap();
        String maPN = (form.getMaPN() == null || form.getMaPN().isBlank())
            ? "PN" + System.currentTimeMillis()
            : form.getMaPN();
        phieuNhap.setMaPN(maPN);
        phieuNhap.setNgayNhap(LocalDateTime.now());
        phieuNhap.setNhaCungCap(nhaCungCap);
        phieuNhap.setNhanVienQuanLy(nhanVienQuanLy);
        phieuNhap.setPhieuDeNghiNhap(phieuDeNghiNhap);
        phieuNhap.setTrangThai(TrangThaiPhieuNhap.CHO_NHAP_KHO);
        phieuNhap.setTongTienThucTe(BigDecimal.ZERO);
        phieuNhapRepository.save(phieuNhap);

        List<ChiTietPhieuNhap> chiTietPhieuNhaps = new ArrayList<>();
        BigDecimal tongTienThucTe = BigDecimal.ZERO;
        int index = 1;

        for (ChiTietPhieuNhapForm chiTietForm : form.getChiTietPhieuNhaps()) {
            if (chiTietForm.getMaSP() == null || chiTietForm.getMaSP().isBlank()) {
                continue;
            }

            SanPham sanPham = sanPhamService.getById(chiTietForm.getMaSP());
            int soLuongThucNhap = chiTietForm.getSoLuongThucNhap() == null || chiTietForm.getSoLuongThucNhap() <= 0
                ? 1
                : chiTietForm.getSoLuongThucNhap();
            BigDecimal giaNhapThucTe = chiTietForm.getGiaNhapThucTe() == null
                ? BigDecimal.ZERO
                : chiTietForm.getGiaNhapThucTe();

            // Giai doan tao phieu nhap chua doi chieu hoa don, tam gan IMEI placeholder.
            String pendingImei = "PENDING-" + sanPham.getMaSP() + "-" + index;
            index++;

            ChiTietPhieuNhap chiTiet = new ChiTietPhieuNhap();
            chiTiet.setId(new ChiTietPhieuNhapId(phieuNhap.getMaPN(), sanPham.getMaSP(), pendingImei));
            chiTiet.setPhieuNhap(phieuNhap);
            chiTiet.setSanPham(sanPham);
            chiTiet.setSoLuongThucNhap(soLuongThucNhap);
            chiTiet.setGiaNhapThucTe(giaNhapThucTe);
            chiTietPhieuNhaps.add(chiTiet);

            tongTienThucTe = tongTienThucTe.add(giaNhapThucTe.multiply(BigDecimal.valueOf(soLuongThucNhap)));
        }

        chiTietPhieuNhapRepository.saveAll(chiTietPhieuNhaps);
        phieuNhap.setTongTienThucTe(tongTienThucTe);
        return phieuNhap;
    }

    @Transactional
    public void xacNhanNhapKho(String maPN, XacNhanNhapKhoForm form) {
        PhieuNhap phieuNhap = getById(maPN);
        if (phieuNhap.getTrangThai() != TrangThaiPhieuNhap.CHO_NHAP_KHO) {
            throw new IllegalStateException("Chi xac nhan nhap kho cho phieu dang CHO_NHAP_KHO");
        }
        if (!form.isKhopVoiHoaDon()) {
            throw new IllegalStateException("Can xac nhan doi chieu hoa don truoc khi nhap kho");
        }

        chiTietPhieuNhapRepository.deleteByPhieuNhap_MaPN(maPN);

        List<ChiTietPhieuNhap> chiTietMoi = new ArrayList<>();
        BigDecimal tongTienThucTe = BigDecimal.ZERO;

        for (ChiTietPhieuNhapForm item : form.getChiTietPhieuNhaps()) {
            if (item.getMaSP() == null || item.getMaSP().isBlank()) {
                continue;
            }
            if (item.getSoIMEI() == null || item.getSoIMEI().isBlank()) {
                throw new IllegalArgumentException("So IMEI khong duoc de trong khi xac nhan nhap kho");
            }

            SanPham sanPham = sanPhamService.getById(item.getMaSP());
            int soLuong = item.getSoLuongThucNhap() == null || item.getSoLuongThucNhap() <= 0 ? 1 : item.getSoLuongThucNhap();
            BigDecimal giaNhap = item.getGiaNhapThucTe() == null ? BigDecimal.ZERO : item.getGiaNhapThucTe();

            ChiTietPhieuNhap chiTiet = new ChiTietPhieuNhap();
            chiTiet.setId(new ChiTietPhieuNhapId(maPN, sanPham.getMaSP(), item.getSoIMEI().trim()));
            chiTiet.setPhieuNhap(phieuNhap);
            chiTiet.setSanPham(sanPham);
            chiTiet.setSoLuongThucNhap(soLuong);
            chiTiet.setGiaNhapThucTe(giaNhap);
            chiTietMoi.add(chiTiet);

            tongTienThucTe = tongTienThucTe.add(giaNhap.multiply(BigDecimal.valueOf(soLuong)));
            sanPhamService.increaseStock(sanPham.getMaSP(), soLuong);
        }

        chiTietPhieuNhapRepository.saveAll(chiTietMoi);
        phieuNhap.setTrangThai(TrangThaiPhieuNhap.DA_NHAP_KHO);
        phieuNhap.setTongTienThucTe(tongTienThucTe);
    }
}
