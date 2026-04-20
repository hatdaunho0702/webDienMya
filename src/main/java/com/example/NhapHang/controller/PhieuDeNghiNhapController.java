package com.example.NhapHang.controller;

import com.example.NhapHang.dto.ChiTietDeNghiForm;
import com.example.NhapHang.dto.PhieuDeNghiNhapForm;
import com.example.NhapHang.model.PhieuDeNghiNhap;
import com.example.NhapHang.service.NhanVienService;
import com.example.NhapHang.service.PhieuDeNghiNhapService;
import com.example.NhapHang.service.SanPhamService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PhieuDeNghiNhapController {

    private final PhieuDeNghiNhapService phieuDeNghiNhapService;
    private final NhanVienService nhanVienService;
    private final SanPhamService sanPhamService;

    public PhieuDeNghiNhapController(
        PhieuDeNghiNhapService phieuDeNghiNhapService,
        NhanVienService nhanVienService,
        SanPhamService sanPhamService
    ) {
        this.phieuDeNghiNhapService = phieuDeNghiNhapService;
        this.nhanVienService = nhanVienService;
        this.sanPhamService = sanPhamService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/phieu-de-nghi";
    }

    @GetMapping("/phieu-de-nghi")
    public String listPhieuDeNghi(Model model) {
        model.addAttribute("phieuDeNghiList", phieuDeNghiNhapService.findAll());
        model.addAttribute("activeMenu", "phieu-de-nghi");
        return "phieu-de-nghi-list";
    }

    @GetMapping("/phieu-de-nghi/new")
    public String showCreateForm(Model model) {
        PhieuDeNghiNhapForm form = new PhieuDeNghiNhapForm();
        form.getChiTietDeNghis().add(new ChiTietDeNghiForm());
        populateFormModel(model, form);
        model.addAttribute("formAction", "/phieu-de-nghi");
        model.addAttribute("formTitle", "Tao phieu de nghi nhap hang");
        return "phieu-de-nghi-form";
    }

    @PostMapping("/phieu-de-nghi")
    public String createPhieuDeNghi(
        @Valid @ModelAttribute("phieuDeNghiForm") PhieuDeNghiNhapForm form,
        BindingResult bindingResult,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        if (form.getChiTietDeNghis().isEmpty()) {
            form.getChiTietDeNghis().add(new ChiTietDeNghiForm());
        }

        if (bindingResult.hasErrors()) {
            populateFormModel(model, form);
            model.addAttribute("formAction", "/phieu-de-nghi");
            model.addAttribute("formTitle", "Tao phieu de nghi nhap hang");
            return "phieu-de-nghi-form";
        }

        phieuDeNghiNhapService.taoPhieuDeNghi(form);
        redirectAttributes.addFlashAttribute("successMessage", "Da tao phieu de nghi, trang thai CHO_DUYET");
        return "redirect:/phieu-de-nghi";
    }

    @PostMapping("/phieu-de-nghi/{maPDN}/tu-choi")
    public String tuChoiPhieu(@PathVariable String maPDN, RedirectAttributes redirectAttributes) {
        phieuDeNghiNhapService.tuChoiPhieu(maPDN);
        redirectAttributes.addFlashAttribute("successMessage", "Da tu choi phieu de nghi. Yeu cau thuc hien lap lai phieu.");
        return "redirect:/phieu-de-nghi";
    }

    @PostMapping("/phieu-de-nghi/{maPDN}/duyet")
    public String duyetPhieu(@PathVariable String maPDN, RedirectAttributes redirectAttributes) {
        PhieuDeNghiNhap phieu = phieuDeNghiNhapService.duyetPhieu(maPDN);
        redirectAttributes.addFlashAttribute("successMessage", "Da duyet phieu " + phieu.getMaPDN() + ". Vui long tao phieu nhap.");
        return "redirect:/phieu-nhap/tao-tu-de-nghi/" + maPDN;
    }

    private void populateFormModel(Model model, PhieuDeNghiNhapForm form) {
        model.addAttribute("phieuDeNghiForm", form);
        model.addAttribute("nhanVienList", nhanVienService.findAll());
        model.addAttribute("sanPhamList", sanPhamService.findAll());
        model.addAttribute("activeMenu", "phieu-de-nghi");
    }
}
