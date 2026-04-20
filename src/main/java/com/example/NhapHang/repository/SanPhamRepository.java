package com.example.NhapHang.repository;

import com.example.NhapHang.model.SanPham;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SanPhamRepository extends JpaRepository<SanPham, String> {

	@Query("""
		select sp
		from SanPham sp
		where lower(sp.maSP) like lower(concat('%', :keyword, '%'))
		   or lower(sp.tenSP) like lower(concat('%', :keyword, '%'))
		   or lower(coalesce(sp.loai, '')) like lower(concat('%', :keyword, '%'))
		order by sp.tenSP asc
		""")
	List<SanPham> searchForPos(@Param("keyword") String keyword, Pageable pageable);

	List<SanPham> findTop8ByLoaiIgnoreCaseAndMaSPNotAndSoLuongTonGreaterThanOrderByTenSPAsc(String loai, String maSP, Integer soLuongTon);

	List<SanPham> findTop8ByMaSPNotAndSoLuongTonGreaterThanOrderByTenSPAsc(String maSP, Integer soLuongTon);
}
