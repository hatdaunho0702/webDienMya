package com.example.NhapHang.service;

import com.example.NhapHang.dto.SalesDTO;
import com.example.NhapHang.dto.SalesLineItemDTO;
import com.example.NhapHang.model.ChiTietHoaDon;
import com.example.NhapHang.model.ChiTietHoaDonId;
import com.example.NhapHang.model.BuocXuLyPhieuBaoHanh;
import com.example.NhapHang.model.HoaDon;
import com.example.NhapHang.model.KhachHang;
import com.example.NhapHang.model.NhanVien;
import com.example.NhapHang.model.PhieuBaoHanh;
import com.example.NhapHang.model.SanPham;
import com.example.NhapHang.model.TrangThaiHoaDon;
import com.example.NhapHang.model.TrangThaiPhieuBaoHanh;
import com.example.NhapHang.repository.ChiTietHoaDonRepository;
import com.example.NhapHang.repository.ChiTietPhieuNhapRepository;
import com.example.NhapHang.repository.HoaDonRepository;
import com.example.NhapHang.repository.KhachHangRepository;
import com.example.NhapHang.repository.PhieuBaoHanhRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class BanHangService {

    private final KhachHangRepository khachHangRepository;
    private final HoaDonRepository hoaDonRepository;
    private final ChiTietHoaDonRepository chiTietHoaDonRepository;
    private final ChiTietPhieuNhapRepository chiTietPhieuNhapRepository;
    private final PhieuBaoHanhRepository phieuBaoHanhRepository;
    private final NhanVienService nhanVienService;
    private final SanPhamService sanPhamService;

    public BanHangService(
        KhachHangRepository khachHangRepository,
        HoaDonRepository hoaDonRepository,
        ChiTietHoaDonRepository chiTietHoaDonRepository,
        ChiTietPhieuNhapRepository chiTietPhieuNhapRepository,
        PhieuBaoHanhRepository phieuBaoHanhRepository,
        NhanVienService nhanVienService,
        SanPhamService sanPhamService
    ) {
        this.khachHangRepository = khachHangRepository;
        this.hoaDonRepository = hoaDonRepository;
        this.chiTietHoaDonRepository = chiTietHoaDonRepository;
        this.chiTietPhieuNhapRepository = chiTietPhieuNhapRepository;
        this.phieuBaoHanhRepository = phieuBaoHanhRepository;
        this.nhanVienService = nhanVienService;
        this.sanPhamService = sanPhamService;
    }

    public Optional<KhachHang> findKhachHangByPhone(String soDienThoai) {
        if (soDienThoai == null || soDienThoai.isBlank()) {
            return Optional.empty();
        }
        return khachHangRepository.findBySoDienThoai(soDienThoai.trim());
    }

    public List<SanPham> searchSanPham(String keyword) {
        return sanPhamService.searchForPos(keyword);
    }

    public List<SanPham> findSanPhamTuongTu(String maSP) {
        return sanPhamService.findSimilarProducts(maSP);
    }

    public List<String> getAvailableImei(String maSP) {
        return chiTietPhieuNhapRepository.findAvailableImeiByMaSP(maSP);
    }

    public HoaDon getInvoiceById(String maHD) {
        HoaDon hoaDon = hoaDonRepository.findByMaHD(maHD)
            .orElseThrow(() -> new IllegalArgumentException("Khong tim thay hoa don voi ma=" + maHD));
        BigDecimal computedTotal = calculateTongTien(hoaDon.getChiTietHoaDons());
        if (hoaDon.getTongTien() == null || hoaDon.getTongTien().compareTo(computedTotal) != 0) {
            hoaDon.setTongTien(computedTotal);
        }
        return hoaDon;
    }

    @Transactional
    public void createInvoice(SalesDTO dto) {
        if (dto.getLineItems() == null || dto.getLineItems().isEmpty()) {
            throw new IllegalArgumentException("Hoa don phai co it nhat mot san pham");
        }

        KhachHang khachHang = resolveKhachHang(dto.getSoDienThoai(), dto.getTenKhachHang());
        NhanVien nhanVien = nhanVienService.getById(dto.getMaNV());

        String maHD = "HD" + System.currentTimeMillis();
        HoaDon hoaDon = new HoaDon();
        hoaDon.setMaHD(maHD);
        hoaDon.setKhachHang(khachHang);
        hoaDon.setNhanVien(nhanVien);
        hoaDon.setNgayLap(LocalDateTime.now());
        hoaDon.setTrangThai(TrangThaiHoaDon.CHO_THANH_TOAN);
        hoaDon.setTongTien(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP));
        hoaDonRepository.save(hoaDon);

        List<ChiTietHoaDon> chiTietHoaDons = new ArrayList<>();
        BigDecimal tongTien = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        Set<String> imeiUsed = new HashSet<>();

        for (SalesLineItemDTO lineItem : dto.getLineItems()) {
            SanPham sanPham = sanPhamService.getById(lineItem.getMaSP());
            int soLuong = lineItem.getSoLuong() == null ? 0 : lineItem.getSoLuong();
            int tonKho = sanPham.getSoLuongTon() == null ? 0 : sanPham.getSoLuongTon();
            if (soLuong <= 0) {
                throw new IllegalArgumentException("So luong phai lon hon 0 cho san pham " + sanPham.getMaSP());
            }
            if (tonKho < soLuong) {
                throw new IllegalStateException("Het hang - Tu van mau khac: " + sanPham.getTenSP());
            }

            String soImei = lineItem.getSoIMEI() == null ? "" : lineItem.getSoIMEI().trim();
            if (soImei.isBlank()) {
                throw new IllegalArgumentException("Vui long chon IMEI cho san pham " + sanPham.getTenSP());
            }

            String imeiKey = sanPham.getMaSP() + "|" + soImei;
            if (!imeiUsed.add(imeiKey)) {
                throw new IllegalArgumentException("IMEI bi trung trong cung hoa don: " + soImei);
            }

            List<String> availableImei = getAvailableImei(sanPham.getMaSP());
            if (!availableImei.contains(soImei)) {
                throw new IllegalStateException("IMEI khong con trong kho: " + soImei);
            }

            BigDecimal donGia = lineItem.getDonGia() == null ? sanPham.getGiaBan() : lineItem.getDonGia();
            if (donGia == null || donGia.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Don gia khong hop le cho san pham " + sanPham.getMaSP());
            }
            donGia = donGia.setScale(2, RoundingMode.HALF_UP);
            BigDecimal thanhTien = donGia.multiply(BigDecimal.valueOf(soLuong)).setScale(2, RoundingMode.HALF_UP);

            ChiTietHoaDon chiTiet = new ChiTietHoaDon();
            chiTiet.setId(new ChiTietHoaDonId(maHD, sanPham.getMaSP(), soImei));
            chiTiet.setHoaDon(hoaDon);
            chiTiet.setSanPham(sanPham);
            chiTiet.setSoLuong(soLuong);
            chiTiet.setDonGia(donGia);
            chiTiet.setThanhTien(thanhTien);
            chiTietHoaDons.add(chiTiet);

            tongTien = tongTien.add(thanhTien).setScale(2, RoundingMode.HALF_UP);
            sanPhamService.decreaseStock(sanPham.getMaSP(), soLuong);
        }

        chiTietHoaDonRepository.saveAll(chiTietHoaDons);
        hoaDon.setTongTien(tongTien);
        hoaDonRepository.save(hoaDon);

        dto.setGeneratedMaHD(maHD);
    }

    @Transactional
    public void confirmPayment(String maHD) {
        HoaDon hoaDon = hoaDonRepository.findByMaHD(maHD)
            .orElseThrow(() -> new IllegalArgumentException("Khong tim thay hoa don voi ma=" + maHD));

        if (hoaDon.getTrangThai() == TrangThaiHoaDon.DA_HUY) {
            throw new IllegalStateException("Khong the thanh toan hoa don da huy");
        }
        if (hoaDon.getTrangThai() == TrangThaiHoaDon.DA_THANH_TOAN) {
            return;
        }

        BigDecimal tongTien = calculateTongTien(hoaDon.getChiTietHoaDons());
        hoaDon.setTongTien(tongTien);
        hoaDon.setTrangThai(TrangThaiHoaDon.DA_THANH_TOAN);
        hoaDon.setNgayThanhToan(LocalDateTime.now());
        hoaDonRepository.save(hoaDon);

        createWarrantyTicketsFromInvoice(hoaDon);
    }

    private void createWarrantyTicketsFromInvoice(HoaDon hoaDon) {
        List<ChiTietHoaDon> chiTietHoaDons = hoaDon.getChiTietHoaDons();
        if (chiTietHoaDons == null || chiTietHoaDons.isEmpty()) {
            return;
        }

        LocalDateTime now = LocalDateTime.now();
        int sequence = 0;
        for (ChiTietHoaDon chiTiet : chiTietHoaDons) {
            if (chiTiet.getId() == null || chiTiet.getId().getSoIMEI() == null || chiTiet.getId().getSoIMEI().isBlank()) {
                continue;
            }
            String soImei = chiTiet.getId().getSoIMEI().trim();
            if (phieuBaoHanhRepository.existsBySoSerialImeiIgnoreCase(soImei)) {
                continue;
            }

            PhieuBaoHanh phieuBaoHanh = new PhieuBaoHanh();
            phieuBaoHanh.setMaPBH(generateWarrantyCode(sequence++));
            phieuBaoHanh.setTenKhachHang(hoaDon.getKhachHang().getTenKhachHang());
            phieuBaoHanh.setSoDienThoai(hoaDon.getKhachHang().getSoDienThoai());
            phieuBaoHanh.setSanPham(chiTiet.getSanPham());
            phieuBaoHanh.setSoSerialImei(soImei);
            phieuBaoHanh.setNgayMua(
                hoaDon.getNgayThanhToan() != null
                    ? hoaDon.getNgayThanhToan().toLocalDate()
                    : hoaDon.getNgayLap().toLocalDate()
            );
            phieuBaoHanh.setHoaDonTheBaoHanh(hoaDon.getMaHD());
            phieuBaoHanh.setMoTaLoi("Phieu bao hanh tao tu dong sau khi xac nhan thanh toan");
            phieuBaoHanh.setTinhTrangMay("Cho tiep nhan thong tin loi tu khach hang");
            phieuBaoHanh.setTrangThai(TrangThaiPhieuBaoHanh.DANG_XU_LY);
            phieuBaoHanh.setTienDoXuLy(BuocXuLyPhieuBaoHanh.TIEP_NHAN);
            phieuBaoHanh.setGhiChuNoiBo("Tao tu dong tu hoa don " + hoaDon.getMaHD());
            phieuBaoHanh.setNgayTiepNhan(now);
            phieuBaoHanh.setNgayCapNhat(now);
            phieuBaoHanh.setNgayHenTra(now.toLocalDate().plusDays(7));
            phieuBaoHanh.setNhanVienXuLy(hoaDon.getNhanVien());

            phieuBaoHanhRepository.save(phieuBaoHanh);
        }
    }

    private String generateWarrantyCode(int sequence) {
        String maPBH = "BH" + System.currentTimeMillis() + String.format("%02d", sequence % 100);
        int safety = 0;
        while (phieuBaoHanhRepository.existsById(maPBH)) {
            maPBH = "BH" + System.currentTimeMillis() + String.format("%02d", (sequence + (++safety)) % 100);
        }
        return maPBH;
    }

    private BigDecimal calculateTongTien(List<ChiTietHoaDon> chiTietHoaDons) {
        BigDecimal tongTien = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        if (chiTietHoaDons == null) {
            return tongTien;
        }
        for (ChiTietHoaDon chiTiet : chiTietHoaDons) {
            if (chiTiet.getThanhTien() != null) {
                tongTien = tongTien.add(chiTiet.getThanhTien()).setScale(2, RoundingMode.HALF_UP);
            }
        }
        return tongTien;
    }

    private KhachHang resolveKhachHang(String soDienThoai, String tenKhachHang) {
        if (soDienThoai == null || soDienThoai.isBlank()) {
            throw new IllegalArgumentException("Vui long nhap so dien thoai khach hang");
        }

        String normalizedPhone = soDienThoai.trim();
        Optional<KhachHang> existing = khachHangRepository.findBySoDienThoai(normalizedPhone);
        if (existing.isPresent()) {
            KhachHang khachHang = existing.get();
            if (tenKhachHang != null && !tenKhachHang.isBlank()) {
                khachHang.setTenKhachHang(tenKhachHang.trim());
            }
            return khachHang;
        }

        if (tenKhachHang == null || tenKhachHang.isBlank()) {
            throw new IllegalArgumentException("Khach moi can nhap ten de tao ho so");
        }

        KhachHang khachHang = new KhachHang();
        khachHang.setMaKH("KH" + System.currentTimeMillis());
        khachHang.setTenKhachHang(tenKhachHang.trim());
        khachHang.setSoDienThoai(normalizedPhone);
        return khachHangRepository.save(khachHang);
    }
}
