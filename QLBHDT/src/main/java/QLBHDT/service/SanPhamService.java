package QLBHDT.service;

import QLBHDT.entity.SanPham;

import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface SanPhamService {
    
    // Lấy danh sách sản phẩm theo mã từ cao đến thấp
    List<SanPham> getSanPhamTheoMaGiamDan();

    // Lấy ngẫu nhiên một số sản phẩm
    List<SanPham> getSanPhamNgauNhien();

    // Tìm kiếm sản phẩm theo tên
    List<SanPham> timKiemSanPham(String ten);

    // Xóa sản phẩm (đặt trạng thái về false thay vì xóa khỏi DB)
    String xoaSanPham(String ma);
    
    // Lấy sản phẩm theo mã
    SanPham getSanPhamByMa(String ma);
    
    // Thêm sản phẩm (có kiểm tra lỗi)
    String themSanPham(SanPham sanPham, MultipartFile file);
    
    // Cập nhật sản phẩm (có kiểm tra lỗi)
    String capNhatSanPham(SanPham sanPham, MultipartFile file);
    
    List<SanPham> getAllSanPham();

    List<SanPham> layDanhSachSanPhamTrangChu();  // Lấy danh sách sản phẩm trên trang chủ
    List<SanPham> locSanPham(String loai);        // Lọc sản phẩm theo loại
    String dieuHuongTaiKhoan();                   // Điều hướng đến trang tài khoản
    String dieuHuongGioHang();                    // Điều hướng đến trang giỏ hàng
    String dieuHuongChiTietSanPham(int maSanPham); // Điều hướng đến chi tiết sản phẩm
}
