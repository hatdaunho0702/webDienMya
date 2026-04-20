INSERT INTO NhaCungCap (MaNCC, TenNCC, DiaChi, SoDienThoai) VALUES ('NCC001', 'Cong ty Phan Phoi ABC', 'Ha Noi', '0901001001');
INSERT INTO NhaCungCap (MaNCC, TenNCC, DiaChi, SoDienThoai) VALUES ('NCC002', 'Dai Ly Dien May Minh Phat', 'TP. Ho Chi Minh', '0901001002');
INSERT INTO NhaCungCap (MaNCC, TenNCC, DiaChi, SoDienThoai) VALUES ('NCC003', 'Nha Cung Cap Toan Cau', 'Da Nang', '0901001003');
INSERT INTO NhaCungCap (MaNCC, TenNCC, DiaChi, SoDienThoai) VALUES ('NCC004', 'Sieu Thi Dien Tu TechPro', 'Can Tho', '0901001004');
INSERT INTO NhaCungCap (MaNCC, TenNCC, DiaChi, SoDienThoai) VALUES ('NCC005', 'Tong Kho Smart Home', 'Hai Phong', '0901001005');

INSERT INTO NhanVien (MaNV, HoTen, ChucVu) VALUES ('NV001', 'Nguyen Van An', 'Nhan vien kho');
INSERT INTO NhanVien (MaNV, HoTen, ChucVu) VALUES ('NV002', 'Tran Thi Bich', 'Nhan vien kho');
INSERT INTO NhanVien (MaNV, HoTen, ChucVu) VALUES ('NV003', 'Le Hoang Cuong', 'Quan ly mua hang');
INSERT INTO NhanVien (MaNV, HoTen, ChucVu) VALUES ('NV004', 'Pham Thu Ha', 'Quan ly kho');
INSERT INTO NhanVien (MaNV, HoTen, ChucVu) VALUES ('NV005', 'Do Minh Khang', 'Nhan vien kho');
INSERT INTO NhanVien (MaNV, HoTen, ChucVu) VALUES ('NV006', 'Vu Ngoc Linh', 'Quan ly dieu hanh');

INSERT INTO KhachHang (MaKH, TenKhachHang, SoDienThoai) VALUES ('KH001', 'Le Thi Mai', '0988880001');
INSERT INTO KhachHang (MaKH, TenKhachHang, SoDienThoai) VALUES ('KH002', 'Nguyen Quoc Bao', '0988880002');

INSERT INTO SanPham (MaSP, TenSP, Loai, GiaBan, SoLuongTon, ThoiHanBaoHanh) VALUES ('SP001', 'iPhone 15 128GB', 'Dien thoai', 22990000.00, 20, 12);
INSERT INTO SanPham (MaSP, TenSP, Loai, GiaBan, SoLuongTon, ThoiHanBaoHanh) VALUES ('SP002', 'Samsung Galaxy S24', 'Dien thoai', 21990000.00, 15, 12);
INSERT INTO SanPham (MaSP, TenSP, Loai, GiaBan, SoLuongTon, ThoiHanBaoHanh) VALUES ('SP003', 'Laptop Dell Inspiron 14', 'Laptop', 18990000.00, 8, 24);
INSERT INTO SanPham (MaSP, TenSP, Loai, GiaBan, SoLuongTon, ThoiHanBaoHanh) VALUES ('SP004', 'Tai nghe Sony WH-1000XM5', 'Phu kien', 7990000.00, 30, 12);
INSERT INTO SanPham (MaSP, TenSP, Loai, GiaBan, SoLuongTon, ThoiHanBaoHanh) VALUES ('SP005', 'Apple Watch Series 9', 'Dong ho thong minh', 10990000.00, 12, 12);
INSERT INTO SanPham (MaSP, TenSP, Loai, GiaBan, SoLuongTon, ThoiHanBaoHanh) VALUES ('SP006', 'Xiaomi Pad 6', 'May tinh bang', 9990000.00, 10, 12);
INSERT INTO SanPham (MaSP, TenSP, Loai, GiaBan, SoLuongTon, ThoiHanBaoHanh) VALUES ('SP007', 'Loa JBL Charge 5', 'Loa Bluetooth', 4290000.00, 22, 12);
INSERT INTO SanPham (MaSP, TenSP, Loai, GiaBan, SoLuongTon, ThoiHanBaoHanh) VALUES ('SP008', 'Camera IP Ezviz C6N', 'Camera', 990000.00, 40, 12);

INSERT INTO PhieuDeNghiNhap (MaPDN, NgayLap, MaNV_Kho, TrangThai, TongTienDuKien) VALUES ('PDN001', CURRENT_TIMESTAMP(), 'NV001', 'CHO_DUYET', 69970000.00);
INSERT INTO PhieuDeNghiNhap (MaPDN, NgayLap, MaNV_Kho, TrangThai, TongTienDuKien) VALUES ('PDN002', CURRENT_TIMESTAMP(), 'NV002', 'CHO_DUYET', 14985000.00);
INSERT INTO PhieuDeNghiNhap (MaPDN, NgayLap, MaNV_Kho, TrangThai, TongTienDuKien) VALUES ('PDN003', CURRENT_TIMESTAMP(), 'NV005', 'TU_CHOI', 8790000.00);
INSERT INTO PhieuDeNghiNhap (MaPDN, NgayLap, MaNV_Kho, TrangThai, TongTienDuKien) VALUES ('PDN004', CURRENT_TIMESTAMP(), 'NV001', 'DA_DUYET', 31980000.00);

INSERT INTO ChiTietDeNghi (MaPDN, MaSP, SoLuongYeuCau, GiaNhapDuKien) VALUES ('PDN001', 'SP001', 2, 21000000.00);
INSERT INTO ChiTietDeNghi (MaPDN, MaSP, SoLuongYeuCau, GiaNhapDuKien) VALUES ('PDN001', 'SP002', 1, 20500000.00);
INSERT INTO ChiTietDeNghi (MaPDN, MaSP, SoLuongYeuCau, GiaNhapDuKien) VALUES ('PDN001', 'SP006', 1, 8497000.00);
INSERT INTO ChiTietDeNghi (MaPDN, MaSP, SoLuongYeuCau, GiaNhapDuKien) VALUES ('PDN002', 'SP007', 3, 3995000.00);
INSERT INTO ChiTietDeNghi (MaPDN, MaSP, SoLuongYeuCau, GiaNhapDuKien) VALUES ('PDN003', 'SP004', 1, 8790000.00);
INSERT INTO ChiTietDeNghi (MaPDN, MaSP, SoLuongYeuCau, GiaNhapDuKien) VALUES ('PDN004', 'SP003', 1, 17990000.00);
INSERT INTO ChiTietDeNghi (MaPDN, MaSP, SoLuongYeuCau, GiaNhapDuKien) VALUES ('PDN004', 'SP005', 1, 13990000.00);

INSERT INTO PhieuNhap (MaPN, NgayNhap, MaNCC, MaNV_QuanLy, TrangThai, MaPDN, TongTienThucTe) VALUES ('PN001', CURRENT_TIMESTAMP(), 'NCC002', 'NV003', 'CHO_NHAP_KHO', 'PDN004', 31980000.00);
INSERT INTO PhieuNhap (MaPN, NgayNhap, MaNCC, MaNV_QuanLy, TrangThai, MaPDN, TongTienThucTe) VALUES ('PN002', CURRENT_TIMESTAMP(), 'NCC001', 'NV003', 'DA_NHAP_KHO', NULL, 86000000.00);

INSERT INTO ChiTietPhieuNhap (MaPN, MaSP, SoIMEI, SoLuongThucNhap, GiaNhapThucTe) VALUES ('PN001', 'SP003', 'PENDING-SP003-1', 1, 17990000.00);
INSERT INTO ChiTietPhieuNhap (MaPN, MaSP, SoIMEI, SoLuongThucNhap, GiaNhapThucTe) VALUES ('PN001', 'SP005', 'PENDING-SP005-2', 1, 13990000.00);
INSERT INTO ChiTietPhieuNhap (MaPN, MaSP, SoIMEI, SoLuongThucNhap, GiaNhapThucTe) VALUES ('PN002', 'SP001', 'IMEI-SP001-0001', 1, 21000000.00);
INSERT INTO ChiTietPhieuNhap (MaPN, MaSP, SoIMEI, SoLuongThucNhap, GiaNhapThucTe) VALUES ('PN002', 'SP001', 'IMEI-SP001-0002', 1, 21000000.00);
INSERT INTO ChiTietPhieuNhap (MaPN, MaSP, SoIMEI, SoLuongThucNhap, GiaNhapThucTe) VALUES ('PN002', 'SP002', 'IMEI-SP002-0001', 1, 20500000.00);
INSERT INTO ChiTietPhieuNhap (MaPN, MaSP, SoIMEI, SoLuongThucNhap, GiaNhapThucTe) VALUES ('PN002', 'SP003', 'IMEI-SP003-0001', 1, 17990000.00);

INSERT INTO PhieuBaoHanh (MaPBH, TenKhachHang, SoDienThoai, MaSP, SoSerialImei, NgayMua, HoaDonTheBaoHanh, MoTaLoi, TinhTrangMay, TrangThai, TienDoXuLy, GhiChuNoiBo, NgayTiepNhan, NgayHenTra, NgayCapNhat, MaNV_XuLy) VALUES ('BH001', 'Nguyen Van Nam', '0909009001', 'SP001', 'IMEI-IP15-001', '2025-04-20', 'HD-BH-001', 'May bi treo logo', 'May con nguyen tem, vo khong xay xat', 'DANG_XU_LY', 'TIEP_NHAN', 'Da tiep nhan va kiem tra so serial', CURRENT_TIMESTAMP(), '2026-04-27', CURRENT_TIMESTAMP(), 'NV004');

INSERT INTO PhieuBaoHanh (MaPBH, TenKhachHang, SoDienThoai, MaSP, SoSerialImei, NgayMua, HoaDonTheBaoHanh, MoTaLoi, TinhTrangMay, TrangThai, TienDoXuLy, GhiChuNoiBo, NgayTiepNhan, NgayHenTra, NgayCapNhat, MaNV_XuLy) VALUES ('BH002', 'Tran Thi Hoa', '0911002002', 'SP003', 'IMEI-DL-003', '2022-03-10', 'HD-BH-002', 'Man hinh chay xanh, may khong khoi dong', 'May da qua su dung, co vet moc nhe', 'DA_GUI_DI', 'GUI_DI', 'Da gui sang trung tam bao hanh, can thay man hinh', CURRENT_TIMESTAMP(), '2026-04-24', CURRENT_TIMESTAMP(), 'NV003');
