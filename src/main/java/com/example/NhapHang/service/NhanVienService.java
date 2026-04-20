package com.example.NhapHang.service;

import com.example.NhapHang.model.NhanVien;
import com.example.NhapHang.repository.NhanVienRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class NhanVienService {

    private final NhanVienRepository nhanVienRepository;

    public NhanVienService(NhanVienRepository nhanVienRepository) {
        this.nhanVienRepository = nhanVienRepository;
    }

    public List<NhanVien> findAll() {
        return nhanVienRepository.findAll();
    }

    public NhanVien getById(String maNV) {
        return nhanVienRepository.findById(maNV)
            .orElseThrow(() -> new IllegalArgumentException("Khong tim thay nhan vien voi ma=" + maNV));
    }
}
