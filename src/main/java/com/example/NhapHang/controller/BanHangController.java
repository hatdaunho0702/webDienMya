package com.example.NhapHang.controller;

import com.example.NhapHang.dto.SalesDTO;
import com.example.NhapHang.model.HoaDon;
import com.example.NhapHang.model.KhachHang;
import com.example.NhapHang.model.SanPham;
import com.example.NhapHang.service.BanHangService;
import com.example.NhapHang.service.NhanVienService;
import jakarta.validation.Valid;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BanHangController {

    private final BanHangService banHangService;
    private final NhanVienService nhanVienService;

    public BanHangController(BanHangService banHangService, NhanVienService nhanVienService) {
        this.banHangService = banHangService;
        this.nhanVienService = nhanVienService;
    }

    @GetMapping("/ban-hang")
    public String showPosForm(Model model) {
        SalesDTO salesDTO = new SalesDTO();
        var nhanVienList = nhanVienService.findAll();
        if (!nhanVienList.isEmpty()) {
            salesDTO.setMaNV(nhanVienList.get(0).getMaNV());
        }

        model.addAttribute("salesForm", salesDTO);
        model.addAttribute("nhanVienList", nhanVienList);
        model.addAttribute("activeMenu", "ban-hang");
        return "sales-pos";
    }

    @PostMapping("/ban-hang/thanh-toan")
    public String thanhToan(
        @Valid @ModelAttribute("salesForm") SalesDTO salesDTO,
        BindingResult bindingResult,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("nhanVienList", nhanVienService.findAll());
            model.addAttribute("activeMenu", "ban-hang");
            model.addAttribute("errorMessage", "Du lieu hoa don chua hop le");
            return "sales-pos";
        }

        try {
            banHangService.createInvoice(salesDTO);
            redirectAttributes.addFlashAttribute("successMessage", "Thanh toan thanh cong, da xuat hoa don " + salesDTO.getGeneratedMaHD());
            return "redirect:/ban-hang/hoa-don/" + salesDTO.getGeneratedMaHD();
        } catch (IllegalArgumentException | IllegalStateException | DataIntegrityViolationException ex) {
            model.addAttribute("nhanVienList", nhanVienService.findAll());
            model.addAttribute("activeMenu", "ban-hang");
            model.addAttribute("errorMessage", ex.getMessage());
            return "sales-pos";
        }
    }

    @GetMapping("/ban-hang/hoa-don/{maHD}")
    public String viewInvoiceDetail(@PathVariable String maHD, Model model) {
        HoaDon hoaDon = banHangService.getInvoiceById(maHD);
        model.addAttribute("hoaDon", hoaDon);
        model.addAttribute("activeMenu", "ban-hang");
        return "invoice-detail";
    }

    @PostMapping("/ban-hang/hoa-don/{maHD}/xac-nhan-thanh-toan")
    public String confirmPayment(@PathVariable String maHD, RedirectAttributes redirectAttributes) {
        try {
            banHangService.confirmPayment(maHD);
            redirectAttributes.addFlashAttribute("successMessage", "Da xac nhan thanh toan va chuyen don sang bo phan bao hanh: " + maHD);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/ban-hang/hoa-don/" + maHD;
    }

    @GetMapping("/ban-hang/api/khach-hang")
    @ResponseBody
    public Map<String, Object> findKhachHang(@RequestParam(required = false) String soDienThoai) {
        Optional<KhachHang> khachHang = banHangService.findKhachHangByPhone(soDienThoai);
        Map<String, Object> result = new LinkedHashMap<>();
        if (khachHang.isEmpty()) {
            result.put("found", false);
            return result;
        }

        result.put("found", true);
        result.put("maKH", khachHang.get().getMaKH());
        result.put("tenKhachHang", khachHang.get().getTenKhachHang());
        result.put("soDienThoai", khachHang.get().getSoDienThoai());
        return result;
    }

    @GetMapping("/ban-hang/api/san-pham")
    @ResponseBody
    public List<Map<String, Object>> searchSanPham(@RequestParam(defaultValue = "") String keyword) {
        return banHangService.searchSanPham(keyword).stream().map(this::toSanPhamMap).toList();
    }

    @GetMapping("/ban-hang/api/san-pham/{maSP}/imei")
    @ResponseBody
    public Map<String, Object> getImeiBySanPham(@PathVariable String maSP) {
        List<String> imeiList = banHangService.getAvailableImei(maSP);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("maSP", maSP);
        result.put("imeiList", imeiList);
        return result;
    }

    @GetMapping("/ban-hang/api/san-pham/{maSP}/tuong-tu")
    @ResponseBody
    public List<Map<String, Object>> getSanPhamTuongTu(@PathVariable String maSP) {
        return banHangService.findSanPhamTuongTu(maSP).stream().map(this::toSanPhamMap).toList();
    }

    private Map<String, Object> toSanPhamMap(SanPham sanPham) {
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("maSP", sanPham.getMaSP());
        row.put("tenSP", sanPham.getTenSP());
        row.put("loai", sanPham.getLoai());
        row.put("giaBan", sanPham.getGiaBan());
        row.put("soLuongTon", sanPham.getSoLuongTon());
        row.put("hetHang", sanPham.getSoLuongTon() == null || sanPham.getSoLuongTon() <= 0);
        return row;
    }
}
