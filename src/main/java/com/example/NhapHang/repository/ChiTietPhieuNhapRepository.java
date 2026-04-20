package com.example.NhapHang.repository;

import com.example.NhapHang.model.ChiTietPhieuNhap;
import com.example.NhapHang.model.ChiTietPhieuNhapId;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface ChiTietPhieuNhapRepository extends JpaRepository<ChiTietPhieuNhap, ChiTietPhieuNhapId> {

	List<ChiTietPhieuNhap> findAllByPhieuNhap_MaPN(String maPN);

	@Transactional
	void deleteByPhieuNhap_MaPN(String maPN);

	@Query("""
		select c.id.soIMEI
		from ChiTietPhieuNhap c
		where c.sanPham.maSP = :maSP
		  and c.id.soIMEI not like 'PENDING-%'
		  and c.id.soIMEI not in (
		      select d.id.soIMEI
		      from ChiTietHoaDon d
		      where d.sanPham.maSP = :maSP
		  )
		order by c.id.soIMEI asc
		""")
	List<String> findAvailableImeiByMaSP(@Param("maSP") String maSP);
}
