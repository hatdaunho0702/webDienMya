package com.example.NhapHang.service;

import com.example.NhapHang.model.NhaCungCap;
import com.example.NhapHang.repository.NhaCungCapRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class NhaCungCapService {

    private final NhaCungCapRepository nhaCungCapRepository;

    public NhaCungCapService(NhaCungCapRepository nhaCungCapRepository) {
        this.nhaCungCapRepository = nhaCungCapRepository;
    }

    public List<NhaCungCap> findAll() {
        return nhaCungCapRepository.findAll();
    }

    public NhaCungCap getById(String maNCC) {
        return nhaCungCapRepository.findById(maNCC)
            .orElseThrow(() -> new IllegalArgumentException("Khong tim thay nha cung cap voi ma=" + maNCC));
    }
}
