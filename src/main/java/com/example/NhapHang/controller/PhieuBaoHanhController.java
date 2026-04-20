package com.example.NhapHang.controller;

import com.example.NhapHang.dto.PhieuBaoHanhForm;
import com.example.NhapHang.dto.XuLyPhieuBaoHanhForm;
import com.example.NhapHang.model.PhieuBaoHanh;
import com.example.NhapHang.service.PhieuBaoHanhService.SoldWarrantyInfo;
import com.example.NhapHang.service.NhanVienService;
import com.example.NhapHang.service.PhieuBaoHanhService;
import com.example.NhapHang.service.SanPhamService;
import jakarta.validation.Valid;
import java.util.LinkedHashMap;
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
public class PhieuBaoHanhController {

    private final PhieuBaoHanhService phieuBaoHanhService;
    private final SanPhamService sanPhamService;
    private final NhanVienService nhanVienService;

    public PhieuBaoHanhController(
        PhieuBaoHanhService phieuBaoHanhService,
        SanPhamService sanPhamService,
        NhanVienService nhanVienService
    ) {
        this.phieuBaoHanhService = phieuBaoHanhService;
        this.sanPhamService = sanPhamService;
        this.nhanVienService = nhanVienService;
    }

    @GetMapping("/bao-hanh")
    public String listWarrantyTickets(
        @RequestParam(required = false) String keyword,
        @RequestParam(required = false, defaultValue = "ALL") String trangThai,
        Model model
    ) {
        model.addAttribute("phieuBaoHanhList", phieuBaoHanhService.findAll(keyword, trangThai));
        model.addAttribute("keyword", keyword);
        model.addAttribute("trangThai", trangThai);
        model.addAttribute("trangThaiOptions", phieuBaoHanhService.getTrangThaiLoc());
        model.addAttribute("activeMenu", "bao-hanh");
        return "bao-hanh-list";
    }

    @GetMapping("/bao-hanh/tiep-nhan")
    public String showCreateForm(Model model) {
        populateCreateForm(model, new PhieuBaoHanhForm());
        model.addAttribute("formAction", "/bao-hanh/tiep-nhan");
        model.addAttribute("formTitle", "Tiep nhan bao hanh");
        return "bao-hanh-tiep-nhan";
    }

    @PostMapping("/bao-hanh/tiep-nhan")
    public String createTicket(
        @Valid @ModelAttribute("phieuBaoHanhForm") PhieuBaoHanhForm form,
        BindingResult bindingResult,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        if (bindingResult.hasErrors()) {
            populateCreateForm(model, form);
            model.addAttribute("formAction", "/bao-hanh/tiep-nhan");
            model.addAttribute("formTitle", "Tiep nhan bao hanh");
            return "bao-hanh-tiep-nhan";
        }

        try {
            PhieuBaoHanh phieuBaoHanh = phieuBaoHanhService.taoPhieuBaoHanh(form);
            redirectAttributes.addFlashAttribute("successMessage", "Da tao phieu bao hanh: " + phieuBaoHanh.getMaPBH());
            return "redirect:/bao-hanh";
        } catch (IllegalArgumentException | DataIntegrityViolationException ex) {
            populateCreateForm(model, form);
            model.addAttribute("formAction", "/bao-hanh/tiep-nhan");
            model.addAttribute("formTitle", "Tiep nhan bao hanh");
            model.addAttribute("errorMessage", ex.getMessage());
            return "bao-hanh-tiep-nhan";
        }
    }

    @GetMapping("/bao-hanh/{maPBH}/xu-ly")
    public String showProcessForm(@PathVariable String maPBH, Model model) {
        PhieuBaoHanh phieuBaoHanh = phieuBaoHanhService.getById(maPBH);
        XuLyPhieuBaoHanhForm form = new XuLyPhieuBaoHanhForm();
        if (phieuBaoHanh.getNhanVienXuLy() != null) {
            form.setMaNVXuLy(phieuBaoHanh.getNhanVienXuLy().getMaNV());
        }
        model.addAttribute("phieuBaoHanh", phieuBaoHanh);
        model.addAttribute("xuLyForm", form);
        model.addAttribute("nhanVienList", nhanVienService.findAll());
        model.addAttribute("activeMenu", "bao-hanh");
        return "bao-hanh-xu-ly";
    }

    @PostMapping("/bao-hanh/{maPBH}/kiem-tra")
    public String chuyenQuaKiemTra(
        @PathVariable String maPBH,
        @ModelAttribute("xuLyForm") XuLyPhieuBaoHanhForm form,
        RedirectAttributes redirectAttributes,
        Model model
    ) {
        return executeProcessAction(maPBH, form, redirectAttributes, model, "kiem tra", () -> phieuBaoHanhService.chuyenQuaKiemTra(maPBH, form));
    }

    @PostMapping("/bao-hanh/{maPBH}/gui-di")
    public String guiDi(
        @PathVariable String maPBH,
        @ModelAttribute("xuLyForm") XuLyPhieuBaoHanhForm form,
        RedirectAttributes redirectAttributes,
        Model model
    ) {
        return executeProcessAction(maPBH, form, redirectAttributes, model, "gui di", () -> phieuBaoHanhService.guiDiBaoHanh(maPBH, form));
    }

    @PostMapping("/bao-hanh/{maPBH}/nhan-lai")
    public String nhanLai(
        @PathVariable String maPBH,
        @ModelAttribute("xuLyForm") XuLyPhieuBaoHanhForm form,
        RedirectAttributes redirectAttributes,
        Model model
    ) {
        return executeProcessAction(maPBH, form, redirectAttributes, model, "nhan lai", () -> phieuBaoHanhService.nhanLaiTuBaoHanh(maPBH, form));
    }

    @PostMapping("/bao-hanh/{maPBH}/tra-khach")
    public String traKhach(
        @PathVariable String maPBH,
        @ModelAttribute("xuLyForm") XuLyPhieuBaoHanhForm form,
        RedirectAttributes redirectAttributes,
        Model model
    ) {
        return executeProcessAction(maPBH, form, redirectAttributes, model, "tra khach", () -> phieuBaoHanhService.traKhach(maPBH, form));
    }

    @PostMapping("/bao-hanh/{maPBH}/sua-chua-tinh-phi")
    public String chuyenSuaChuaTinhPhi(
        @PathVariable String maPBH,
        @ModelAttribute("xuLyForm") XuLyPhieuBaoHanhForm form,
        RedirectAttributes redirectAttributes,
        Model model
    ) {
        return executeProcessAction(maPBH, form, redirectAttributes, model, "chuyen sua chua tinh phi", () -> phieuBaoHanhService.chuyenSangSuaChuaTinhPhi(maPBH, form));
    }

    @GetMapping("/bao-hanh/{maPBH}/phieu-hen")
    public String showAppointmentSlip(@PathVariable String maPBH, Model model) {
        model.addAttribute("phieuBaoHanh", phieuBaoHanhService.getById(maPBH));
        model.addAttribute("activeMenu", "bao-hanh");
        return "bao-hanh-phieu-hen";
    }

    @GetMapping("/bao-hanh/api/tra-cuu-imei")
    @ResponseBody
    public Map<String, Object> lookupSoldImei(@RequestParam(required = false) String soSerialImei) {
        Optional<SoldWarrantyInfo> soldWarrantyInfo = phieuBaoHanhService.findSoldWarrantyInfoByImei(soSerialImei);
        Map<String, Object> result = new LinkedHashMap<>();
        if (soldWarrantyInfo.isEmpty()) {
            result.put("found", false);
            return result;
        }

        SoldWarrantyInfo info = soldWarrantyInfo.get();
        result.put("found", true);
        result.put("maSP", info.maSP());
        result.put("tenSP", info.tenSP());
        result.put("tenKhachHang", info.tenKhachHang());
        result.put("soDienThoai", info.soDienThoai());
        result.put("maHoaDon", info.maHoaDon());
        result.put("ngayMua", info.ngayMua() == null ? null : info.ngayMua().toString());
        return result;
    }

    private String executeProcessAction(
        String maPBH,
        XuLyPhieuBaoHanhForm form,
        RedirectAttributes redirectAttributes,
        Model model,
        String successAction,
        Runnable action
    ) {
        try {
            action.run();
            redirectAttributes.addFlashAttribute("successMessage", "Da " + successAction + " phieu bao hanh: " + maPBH);
            return "redirect:/bao-hanh/" + maPBH + "/xu-ly";
        } catch (IllegalArgumentException | IllegalStateException | DataIntegrityViolationException ex) {
            PhieuBaoHanh phieuBaoHanh = phieuBaoHanhService.getById(maPBH);
            model.addAttribute("phieuBaoHanh", phieuBaoHanh);
            model.addAttribute("xuLyForm", form);
            model.addAttribute("nhanVienList", nhanVienService.findAll());
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("activeMenu", "bao-hanh");
            return "bao-hanh-xu-ly";
        }
    }

    private void populateCreateForm(Model model, PhieuBaoHanhForm form) {
        model.addAttribute("phieuBaoHanhForm", form);
        model.addAttribute("sanPhamList", sanPhamService.findAll());
        model.addAttribute("nhanVienList", nhanVienService.findAll());
        model.addAttribute("activeMenu", "bao-hanh");
    }
}