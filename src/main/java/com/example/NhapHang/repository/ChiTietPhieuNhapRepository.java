package com.example.NhapHang.repository;

import com.example.NhapHang.model.ChiTietPhieuNhap;
import com.example.NhapHang.model.ChiTietPhieuNhapId;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

public interface ChiTietPhieuNhapRepository extends JpaRepository<ChiTietPhieuNhap, ChiTietPhieuNhapId> {

	List<ChiTietPhieuNhap> findAllByPhieuNhap_MaPN(String maPN);

	@Transactional
	void deleteByPhieuNhap_MaPN(String maPN);
}
