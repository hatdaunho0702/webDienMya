package com.example.NhapHang.controller;

import com.example.NhapHang.dto.PhieuNhapForm;
import com.example.NhapHang.dto.XacNhanNhapKhoForm;
import com.example.NhapHang.model.ChiTietDeNghi;
import com.example.NhapHang.model.ChiTietPhieuNhap;
import com.example.NhapHang.model.PhieuDeNghiNhap;
import com.example.NhapHang.model.PhieuNhap;
import com.example.NhapHang.service.NhaCungCapService;
import com.example.NhapHang.service.NhanVienService;
import com.example.NhapHang.service.PhieuDeNghiNhapService;
import com.example.NhapHang.service.PhieuNhapService;
import jakarta.validation.Valid;
import java.util.ArrayList;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PhieuNhapController {

    private final PhieuNhapService phieuNhapService;
    private final PhieuDeNghiNhapService phieuDeNghiNhapService;
    private final NhaCungCapService nhaCungCapService;
    private final NhanVienService nhanVienService;

    public PhieuNhapController(
        PhieuNhapService phieuNhapService,
        PhieuDeNghiNhapService phieuDeNghiNhapService,
        NhaCungCapService nhaCungCapService,
        NhanVienService nhanVienService
    ) {
        this.phieuNhapService = phieuNhapService;
        this.phieuDeNghiNhapService = phieuDeNghiNhapService;
        this.nhaCungCapService = nhaCungCapService;
        this.nhanVienService = nhanVienService;
    }

    @GetMapping("/phieu-nhap")
    public String listReceipts(Model model) {
        model.addAttribute("phieuNhapList", phieuNhapService.findAll());
        model.addAttribute("activeMenu", "phieu-nhap");
        return "phieu-nhap-list";
    }

    @GetMapping("/phieu-nhap/tao-tu-de-nghi/{maPDN}")
    public String showCreateFormFromDeNghi(@PathVariable String maPDN, Model model) {
        PhieuDeNghiNhap phieuDeNghiNhap = phieuDeNghiNhapService.getById(maPDN);
        PhieuNhapForm form = new PhieuNhapForm();
        form.setMaPDN(phieuDeNghiNhap.getMaPDN());
        form.setMaPN("PN" + System.currentTimeMillis());

        var chiTietList = new ArrayList<com.example.NhapHang.dto.ChiTietPhieuNhapForm>();
        for (ChiTietDeNghi chiTietDeNghi : phieuDeNghiNhap.getChiTietDeNghis()) {
            var item = new com.example.NhapHang.dto.ChiTietPhieuNhapForm();
            item.setMaSP(chiTietDeNghi.getSanPham().getMaSP());
            item.setSoLuongThucNhap(chiTietDeNghi.getSoLuongYeuCau());
            item.setGiaNhapThucTe(chiTietDeNghi.getGiaNhapDuKien());
            chiTietList.add(item);
        }
        form.setChiTietPhieuNhaps(chiTietList);

        populateFormModel(model, form);
        model.addAttribute("phieuDeNghi", phieuDeNghiNhap);
        model.addAttribute("formAction", "/phieu-nhap/tao-tu-de-nghi");
        model.addAttribute("formTitle", "Tao phieu nhap hang");
        return "phieu-nhap-form";
    }

    @PostMapping("/phieu-nhap/tao-tu-de-nghi")
    public String saveReceipt(
        @Valid @ModelAttribute("phieuNhapForm") PhieuNhapForm form,
        BindingResult bindingResult,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        if (bindingResult.hasErrors()) {
            populateFormModel(model, form);
            model.addAttribute("phieuDeNghi", phieuDeNghiNhapService.getById(form.getMaPDN()));
            model.addAttribute("formAction", "/phieu-nhap/tao-tu-de-nghi");
            model.addAttribute("formTitle", "Tao phieu nhap hang");
            return "phieu-nhap-form";
        }

        phieuNhapService.taoTuPhieuDeNghi(form);
        redirectAttributes.addFlashAttribute("successMessage", "Da tao phieu nhap voi trang thai CHO_NHAP_KHO");
        return "redirect:/phieu-nhap";
    }

    @GetMapping("/phieu-nhap/{maPN}/doi-chieu")
    public String showDoiChieuForm(@PathVariable String maPN, Model model) {
        PhieuNhap phieuNhap = phieuNhapService.getOrCreateChoNhapKho(maPN);

        XacNhanNhapKhoForm form = new XacNhanNhapKhoForm();
        var details = new ArrayList<com.example.NhapHang.dto.ChiTietPhieuNhapForm>();
        for (ChiTietPhieuNhap chiTiet : phieuNhap.getChiTietPhieuNhaps()) {
            var item = new com.example.NhapHang.dto.ChiTietPhieuNhapForm();
            item.setMaSP(chiTiet.getSanPham().getMaSP());
            item.setSoIMEI(chiTiet.getId().getSoIMEI().startsWith("PENDING-") ? "" : chiTiet.getId().getSoIMEI());
            item.setSoLuongThucNhap(chiTiet.getSoLuongThucNhap());
            item.setGiaNhapThucTe(chiTiet.getGiaNhapThucTe());
            details.add(item);
        }
        form.setChiTietPhieuNhaps(details);

        model.addAttribute("phieuNhap", phieuNhap);
        model.addAttribute("xacNhanForm", form);
        model.addAttribute("activeMenu", "phieu-nhap");
        return "phieu-nhap-doi-chieu";
    }

    @PostMapping("/phieu-nhap/{maPN}/xac-nhan-nhap-kho")
    public String xacNhanNhapKho(
        @PathVariable String maPN,
        @Valid @ModelAttribute("xacNhanForm") XacNhanNhapKhoForm form,
        BindingResult bindingResult,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("phieuNhap", phieuNhapService.getOrCreateChoNhapKho(maPN));
            model.addAttribute("activeMenu", "phieu-nhap");
            return "phieu-nhap-doi-chieu";
        }

        try {
            phieuNhapService.xacNhanNhapKho(maPN, form);
            redirectAttributes.addFlashAttribute("successMessage", "Da doi chieu va xac nhan nhap kho thanh cong");
            return "redirect:/phieu-nhap";
        } catch (IllegalArgumentException | IllegalStateException | DataIntegrityViolationException ex) {
            PhieuNhap phieuNhap = phieuNhapService.findByIdOrNull(maPN);
            if (phieuNhap == null) {
                phieuNhap = phieuNhapService.getOrCreateChoNhapKho(maPN);
            }
            model.addAttribute("phieuNhap", phieuNhap);
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("activeMenu", "phieu-nhap");
            return "phieu-nhap-doi-chieu";
        }
    }

    @PostMapping("/phieu-nhap/{maPN}/tu-choi-nhap-kho")
    public String tuChoiNhapKho(
        @PathVariable String maPN,
        RedirectAttributes redirectAttributes
    ) {
        phieuNhapService.tuChoiNhapKho(maPN);
        redirectAttributes.addFlashAttribute("successMessage", "Da tu choi phieu nhap vi hang khong khop");
        return "redirect:/phieu-nhap";
    }

    @GetMapping("/phieu-nhap/{maPN}/xac-nhan-nhap-kho")
    public String xacNhanNhapKhoByGet(@PathVariable String maPN) {
        return "redirect:/phieu-nhap/" + maPN + "/doi-chieu";
    }

    private void populateFormModel(Model model, PhieuNhapForm form) {
        model.addAttribute("phieuNhapForm", form);
        model.addAttribute("nhaCungCapList", nhaCungCapService.findAll());
        model.addAttribute("nhanVienList", nhanVienService.findAll());
        model.addAttribute("activeMenu", "phieu-nhap");
    }
}
