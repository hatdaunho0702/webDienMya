package com.example.NhapHang.service;

import com.example.NhapHang.dto.PhieuBaoHanhForm;
import com.example.NhapHang.dto.XuLyPhieuBaoHanhForm;
import com.example.NhapHang.model.BuocXuLyPhieuBaoHanh;
import com.example.NhapHang.model.ChiTietHoaDon;
import com.example.NhapHang.model.NhanVien;
import com.example.NhapHang.model.PhieuBaoHanh;
import com.example.NhapHang.model.SanPham;
import com.example.NhapHang.model.TrangThaiHoaDon;
import com.example.NhapHang.model.TrangThaiPhieuBaoHanh;
import com.example.NhapHang.repository.ChiTietHoaDonRepository;
import com.example.NhapHang.repository.PhieuBaoHanhRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class PhieuBaoHanhService {

    private final PhieuBaoHanhRepository phieuBaoHanhRepository;
    private final ChiTietHoaDonRepository chiTietHoaDonRepository;
    private final SanPhamService sanPhamService;
    private final NhanVienService nhanVienService;

    public PhieuBaoHanhService(
        PhieuBaoHanhRepository phieuBaoHanhRepository,
        ChiTietHoaDonRepository chiTietHoaDonRepository,
        SanPhamService sanPhamService,
        NhanVienService nhanVienService
    ) {
        this.phieuBaoHanhRepository = phieuBaoHanhRepository;
        this.chiTietHoaDonRepository = chiTietHoaDonRepository;
        this.sanPhamService = sanPhamService;
        this.nhanVienService = nhanVienService;
    }

    public Optional<SoldWarrantyInfo> findSoldWarrantyInfoByImei(String soSerialImei) {
        if (soSerialImei == null || soSerialImei.isBlank()) {
            return Optional.empty();
        }

        List<ChiTietHoaDon> soldItems = chiTietHoaDonRepository
            .findAllById_SoIMEIIgnoreCaseAndHoaDon_TrangThaiOrderByHoaDon_NgayThanhToanDesc(
                soSerialImei.trim(),
                TrangThaiHoaDon.DA_THANH_TOAN
            );
        if (soldItems.isEmpty()) {
            return Optional.empty();
        }

        ChiTietHoaDon soldItem = soldItems.get(0);
        LocalDateTime ngayMuaDateTime = soldItem.getHoaDon().getNgayThanhToan();
        if (ngayMuaDateTime == null) {
            ngayMuaDateTime = soldItem.getHoaDon().getNgayLap();
        }

        return Optional.of(
            new SoldWarrantyInfo(
                soldItem.getSanPham().getMaSP(),
                soldItem.getSanPham().getTenSP(),
                soldItem.getHoaDon().getKhachHang().getTenKhachHang(),
                soldItem.getHoaDon().getKhachHang().getSoDienThoai(),
                soldItem.getHoaDon().getMaHD(),
                ngayMuaDateTime == null ? null : ngayMuaDateTime.toLocalDate()
            )
        );
    }

    public List<PhieuBaoHanh> findAll(String keyword, String trangThaiFilter) {
        List<PhieuBaoHanh> phieuBaoHanhs = phieuBaoHanhRepository.findAllByOrderByNgayTiepNhanDesc();
        List<TrangThaiPhieuBaoHanh> allowedStatuses = resolveStatuses(trangThaiFilter);
        String normalizedKeyword = keyword == null ? "" : keyword.trim().toLowerCase(Locale.ROOT);

        return phieuBaoHanhs.stream()
            .filter(phieu -> allowedStatuses.isEmpty() || allowedStatuses.contains(phieu.getTrangThai()))
            .filter(phieu -> matchesKeyword(phieu, normalizedKeyword))
            .collect(Collectors.toList());
    }

    public PhieuBaoHanh getById(String maPBH) {
        return phieuBaoHanhRepository.findById(maPBH)
            .orElseThrow(() -> new IllegalArgumentException("Khong tim thay phieu bao hanh voi ma=" + maPBH));
    }

    @Transactional
    public PhieuBaoHanh taoPhieuBaoHanh(PhieuBaoHanhForm form) {
        String maPBH = form.getMaPBH().trim();
        if (phieuBaoHanhRepository.existsById(maPBH)) {
            throw new IllegalArgumentException("Ma phieu bao hanh da ton tai: " + maPBH);
        }

        SoldWarrantyInfo soldWarrantyInfo = findSoldWarrantyInfoByImei(form.getSoSerialImei())
            .orElseThrow(() -> new IllegalArgumentException("Serial/IMEI chua co hoa don da thanh toan"));

        if (!soldWarrantyInfo.maSP().equals(form.getMaSP())) {
            throw new IllegalArgumentException("San pham khong khop voi serial/IMEI da ban");
        }

        SanPham sanPham = sanPhamService.getById(form.getMaSP());
        NhanVien nhanVienXuLy = resolveNhanVien(form.getMaNVXuLy());

        PhieuBaoHanh phieuBaoHanh = new PhieuBaoHanh();
        phieuBaoHanh.setMaPBH(maPBH);
        phieuBaoHanh.setTenKhachHang(form.getTenKhachHang().trim());
        phieuBaoHanh.setSoDienThoai(blankToNull(form.getSoDienThoai()));
        phieuBaoHanh.setSanPham(sanPham);
        phieuBaoHanh.setSoSerialImei(form.getSoSerialImei().trim());
        phieuBaoHanh.setNgayMua(form.getNgayMua());
        phieuBaoHanh.setHoaDonTheBaoHanh(blankToNull(form.getHoaDonTheBaoHanh()));
        phieuBaoHanh.setMoTaLoi(form.getMoTaLoi().trim());
        phieuBaoHanh.setTinhTrangMay(blankToNull(form.getTinhTrangMay()));
        phieuBaoHanh.setNhanVienXuLy(nhanVienXuLy);
        phieuBaoHanh.setTrangThai(TrangThaiPhieuBaoHanh.DANG_XU_LY);
        phieuBaoHanh.setTienDoXuLy(BuocXuLyPhieuBaoHanh.TIEP_NHAN);
        phieuBaoHanh.setNgayTiepNhan(LocalDateTime.now());
        phieuBaoHanh.setNgayCapNhat(LocalDateTime.now());
        phieuBaoHanh.setNgayHenTra(LocalDate.now().plusDays(7));
        phieuBaoHanh.setGhiChuNoiBo(buildNote("Tiep nhan phieu bao hanh", form.getMoTaLoi()));

        if (phieuBaoHanhRepository.existsBySoSerialImeiIgnoreCase(phieuBaoHanh.getSoSerialImei())) {
            throw new IllegalArgumentException("Serial/IMEI da ton tai trong he thong: " + phieuBaoHanh.getSoSerialImei());
        }

        return phieuBaoHanhRepository.save(phieuBaoHanh);
    }

    @Transactional
    public void chuyenQuaKiemTra(String maPBH, XuLyPhieuBaoHanhForm form) {
        PhieuBaoHanh phieuBaoHanh = getById(maPBH);
        ensureTrangThai(phieuBaoHanh, TrangThaiPhieuBaoHanh.DANG_XU_LY, "Chi co the chuyen sang kiem tra khi phieu dang xu ly");
        ensureTienDo(phieuBaoHanh, BuocXuLyPhieuBaoHanh.TIEP_NHAN, "Chi co the kiem tra sau buoc tiep nhan");
        applyProgress(phieuBaoHanh, form, BuocXuLyPhieuBaoHanh.KIEM_TRA, TrangThaiPhieuBaoHanh.DANG_XU_LY, "Chuyen sang kiem tra");
    }

    @Transactional
    public void guiDiBaoHanh(String maPBH, XuLyPhieuBaoHanhForm form) {
        PhieuBaoHanh phieuBaoHanh = getById(maPBH);
        ensureTrangThai(phieuBaoHanh, TrangThaiPhieuBaoHanh.DANG_XU_LY, "Chi co the gui di khi phieu chua chuyen sang trang thai khac");
        ensureTienDo(phieuBaoHanh, BuocXuLyPhieuBaoHanh.KIEM_TRA, "Chi co the gui di sau buoc kiem tra");
        applyProgress(phieuBaoHanh, form, BuocXuLyPhieuBaoHanh.GUI_DI, TrangThaiPhieuBaoHanh.DA_GUI_DI, "Da gui phieu di bao hanh");
    }

    @Transactional
    public void nhanLaiTuBaoHanh(String maPBH, XuLyPhieuBaoHanhForm form) {
        PhieuBaoHanh phieuBaoHanh = getById(maPBH);
        ensureTrangThai(phieuBaoHanh, TrangThaiPhieuBaoHanh.DA_GUI_DI, "Chi co the nhan lai sau khi da gui di");
        ensureTienDo(phieuBaoHanh, BuocXuLyPhieuBaoHanh.GUI_DI, "Chi co the nhan lai sau buoc gui di");
        applyProgress(phieuBaoHanh, form, BuocXuLyPhieuBaoHanh.NHAN_LAI, TrangThaiPhieuBaoHanh.DA_GUI_DI, "Da nhan lai tu trung tam bao hanh");
    }

    @Transactional
    public void traKhach(String maPBH, XuLyPhieuBaoHanhForm form) {
        PhieuBaoHanh phieuBaoHanh = getById(maPBH);
        ensureTrangThai(phieuBaoHanh, TrangThaiPhieuBaoHanh.DA_GUI_DI, "Chi co the tra khach sau khi da nhan lai tu bao hanh");
        ensureTienDo(phieuBaoHanh, BuocXuLyPhieuBaoHanh.NHAN_LAI, "Chi co the tra khach sau buoc nhan lai");
        applyProgress(phieuBaoHanh, form, BuocXuLyPhieuBaoHanh.TRA_KHACH, TrangThaiPhieuBaoHanh.DA_HOAN_TAT, "Da tra khach");
    }

    @Transactional
    public void chuyenSangSuaChuaTinhPhi(String maPBH, XuLyPhieuBaoHanhForm form) {
        PhieuBaoHanh phieuBaoHanh = getById(maPBH);
        if (phieuBaoHanh.isConBaoHanh()) {
            throw new IllegalStateException("Phieu con bao hanh, khong the chuyen sang sua chua tinh phi");
        }
        applyProgress(phieuBaoHanh, form, phieuBaoHanh.getTienDoXuLy(), TrangThaiPhieuBaoHanh.CHUYEN_SUA_CHUA_TINH_PHI, "Chuyen sang sua chua tinh phi do het han bao hanh");
    }

    public List<TrangThaiPhieuBaoHanh> getTrangThaiLoc() {
        List<TrangThaiPhieuBaoHanh> values = new ArrayList<>();
        values.add(null);
        values.add(TrangThaiPhieuBaoHanh.DANG_XU_LY);
        values.add(TrangThaiPhieuBaoHanh.DA_GUI_DI);
        values.add(TrangThaiPhieuBaoHanh.DA_HOAN_TAT);
        values.add(TrangThaiPhieuBaoHanh.CHUYEN_SUA_CHUA_TINH_PHI);
        return values;
    }

    private void applyProgress(
        PhieuBaoHanh phieuBaoHanh,
        XuLyPhieuBaoHanhForm form,
        BuocXuLyPhieuBaoHanh buocXuLy,
        TrangThaiPhieuBaoHanh trangThai,
        String actionLabel
    ) {
        NhanVien nhanVienXuLy = resolveNhanVien(form == null ? null : form.getMaNVXuLy());
        if (nhanVienXuLy != null) {
            phieuBaoHanh.setNhanVienXuLy(nhanVienXuLy);
        }
        phieuBaoHanh.setTienDoXuLy(buocXuLy);
        phieuBaoHanh.setTrangThai(trangThai);
        phieuBaoHanh.setGhiChuNoiBo(appendNote(phieuBaoHanh.getGhiChuNoiBo(), actionLabel, form == null ? null : form.getGhiChuNoiBo()));
        phieuBaoHanh.setNgayCapNhat(LocalDateTime.now());
    }

    private void ensureTrangThai(PhieuBaoHanh phieuBaoHanh, TrangThaiPhieuBaoHanh expected, String message) {
        if (phieuBaoHanh.getTrangThai() != expected) {
            throw new IllegalStateException(message);
        }
    }

    private void ensureTienDo(PhieuBaoHanh phieuBaoHanh, BuocXuLyPhieuBaoHanh expected, String message) {
        if (phieuBaoHanh.getTienDoXuLy() != expected) {
            throw new IllegalStateException(message);
        }
    }

    private boolean matchesKeyword(PhieuBaoHanh phieuBaoHanh, String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return true;
        }
        return contains(phieuBaoHanh.getMaPBH(), keyword)
            || contains(phieuBaoHanh.getTenKhachHang(), keyword)
            || contains(phieuBaoHanh.getSoSerialImei(), keyword)
            || contains(phieuBaoHanh.getTinhTrangMay(), keyword)
            || contains(phieuBaoHanh.getSanPham() != null ? phieuBaoHanh.getSanPham().getTenSP() : null, keyword);
    }

    private boolean contains(String source, String keyword) {
        return source != null && source.toLowerCase(Locale.ROOT).contains(keyword);
    }

    private List<TrangThaiPhieuBaoHanh> resolveStatuses(String trangThaiFilter) {
        if (trangThaiFilter == null || trangThaiFilter.isBlank() || "ALL".equalsIgnoreCase(trangThaiFilter)) {
            return List.of();
        }
        return switch (trangThaiFilter) {
            case "DANG_XU_LY" -> List.of(TrangThaiPhieuBaoHanh.DANG_XU_LY);
            case "DA_GUI_DI" -> List.of(TrangThaiPhieuBaoHanh.DA_GUI_DI);
            case "DA_HOAN_TAT" -> List.of(TrangThaiPhieuBaoHanh.DA_HOAN_TAT);
            case "CHUYEN_SUA_CHUA_TINH_PHI" -> List.of(TrangThaiPhieuBaoHanh.CHUYEN_SUA_CHUA_TINH_PHI);
            default -> List.of();
        };
    }

    private NhanVien resolveNhanVien(String maNV) {
        if (maNV == null || maNV.isBlank()) {
            return null;
        }
        return nhanVienService.getById(maNV);
    }

    private String appendNote(String currentNote, String actionLabel, String newNote) {
        StringBuilder builder = new StringBuilder();
        builder.append("[").append(LocalDateTime.now()).append("] ").append(actionLabel);
        if (newNote != null && !newNote.isBlank()) {
            builder.append(" - ").append(newNote.trim());
        }
        if (currentNote != null && !currentNote.isBlank()) {
            return currentNote + System.lineSeparator() + builder;
        }
        return builder.toString();
    }

    private String buildNote(String title, String note) {
        if (note == null || note.isBlank()) {
            return title;
        }
        return title + " - " + note.trim();
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }

    public record SoldWarrantyInfo(
        String maSP,
        String tenSP,
        String tenKhachHang,
        String soDienThoai,
        String maHoaDon,
        LocalDate ngayMua
    ) {
    }
}