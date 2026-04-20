package com.example.NhapHang.controller;

import com.example.NhapHang.service.SanPhamService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SanPhamController {

    private final SanPhamService sanPhamService;

    public SanPhamController(SanPhamService sanPhamService) {
        this.sanPhamService = sanPhamService;
    }

    @GetMapping("/san-pham")
    public String listProducts(Model model) {
        model.addAttribute("sanPhamList", sanPhamService.findAll());
        model.addAttribute("activeMenu", "san-pham");
        return "product-list";
    }
}
