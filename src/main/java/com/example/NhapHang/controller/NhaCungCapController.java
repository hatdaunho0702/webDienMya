package com.example.NhapHang.controller;

import com.example.NhapHang.service.NhaCungCapService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class NhaCungCapController {

    private final NhaCungCapService nhaCungCapService;

    public NhaCungCapController(NhaCungCapService nhaCungCapService) {
        this.nhaCungCapService = nhaCungCapService;
    }

    @GetMapping("/nha-cung-cap")
    public String listSuppliers(Model model) {
        model.addAttribute("nhaCungCapList", nhaCungCapService.findAll());
        model.addAttribute("activeMenu", "nha-cung-cap");
        return "supplier-list";
    }
}
