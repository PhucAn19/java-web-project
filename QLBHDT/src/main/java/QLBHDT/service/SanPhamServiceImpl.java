package QLBHDT.service;

import QLBHDT.dao.SanPhamDao;
import QLBHDT.entity.SanPham;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;

import static org.springframework.http.HttpStatus.*;

@Service
public class SanPhamServiceImpl implements SanPhamService {

    @Autowired
    private SanPhamDao SPDao;

    @Override
    public List<SanPham> getSanPhamTheoMaGiamDan() {
        return SPDao.findTop4ByTrangthaiTrueOrderByMaDesc();
    }

    @Override
    public List<SanPham> getSanPhamNgauNhien() {
        return SPDao.findRandomActiveProducts(PageRequest.of(0, 8));
    }

    @Override
    public List<SanPham> timKiemSanPham(String ten) {
        if (ten == null || ten.trim().isEmpty()) {
            throw new ResponseStatusException(BAD_REQUEST, "Tên sản phẩm không được để trống!");
        }
        return SPDao.searchByTen(ten);
    }

    @Override
    @Transactional
    public String xoaSanPham(String ma) {
        if (ma == null || ma.trim().isEmpty()) {
            return "Mã sản phẩm không hợp lệ!";
        }

        return SPDao.findById(ma).map(sanPham -> {
            sanPham.setTrangthai(false); // Đặt trạng thái về ngừng bán
            SPDao.save(sanPham);
            return "Sản phẩm đã được xóa (đặt trạng thái về ngừng bán)!";
        }).orElse("Không tìm thấy sản phẩm có mã: " + ma);
    }

    @Override
    public SanPham getSanPhamByMa(String ma) {
        if (ma == null || ma.trim().isEmpty()) {
            throw new ResponseStatusException(BAD_REQUEST, "Mã sản phẩm không hợp lệ!");
        }
        return SPDao.findById(ma)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Không tìm thấy sản phẩm có mã: " + ma));
    }

    @Override
    @Transactional
    public String themSanPham(SanPham sanPham, MultipartFile file) {
        // Kiểm tra hợp lệ
        String validationMessage = validateNewSanPham(sanPham);
        if (validationMessage != null) return validationMessage;

        // Xử lý lưu ảnh nếu có
        if (file != null && !file.isEmpty()) {
            sanPham.setHinhanh(file.getOriginalFilename());
            // TODO: Thêm logic lưu file vào thư mục mong muốn (nếu cần)
        }

        // Mặc định trạng thái là đang bán
        sanPham.setTrangthai(true);

        // Lưu sản phẩm vào cơ sở dữ liệu
        SPDao.save(sanPham);
        return "Thêm sản phẩm thành công!";
    }

    // Phương thức kiểm tra hợp lệ
    private String validateNewSanPham(SanPham sanPham) {
        if (sanPham.getMa() == null || sanPham.getMa().trim().isEmpty()) 
            return "Mã sản phẩm không được để trống!";
        if (SPDao.existsById(sanPham.getMa())) 
            return "Mã sản phẩm đã tồn tại!";
        if (sanPham.getTensp() == null || sanPham.getTensp().trim().isEmpty()) 
            return "Tên sản phẩm không được để trống!";
        if (sanPham.getGiasp() < 0) 
            return "Giá sản phẩm không được là số âm!";
        if (sanPham.getSoluong() == null || sanPham.getSoluong() < 0) 
            return "Số lượng sản phẩm không hợp lệ!";
        if (sanPham.getThuonghieu() == null || sanPham.getThuonghieu().trim().isEmpty()) 
            return "Thương hiệu không được để trống!";
        if (sanPham.getTskt() == null || sanPham.getTskt().trim().isEmpty()) 
            return "Thông số kỹ thuật không được để trống!";
        return null; // Hợp lệ
    }

    @Override
    @Transactional
    public String capNhatSanPham(SanPham sanPham, MultipartFile file) {
        // Kiểm tra hợp lệ
        String validationMessage = validateSanPham(sanPham);
        if (validationMessage != null) return validationMessage;

        return SPDao.findById(sanPham.getMa()).map(existing -> {
            // Cập nhật thông tin sản phẩm
            existing.setTensp(sanPham.getTensp());
            existing.setGiasp(sanPham.getGiasp());
            existing.setSoluong(sanPham.getSoluong());
            existing.setThuonghieu(sanPham.getThuonghieu());
            existing.setTskt(sanPham.getTskt());
            existing.setTrangthai(sanPham.isTrangthai());

            // Xử lý lưu ảnh mới nếu có
            if (file != null && !file.isEmpty()) {
                existing.setHinhanh(file.getOriginalFilename());
                // TODO: Thêm logic lưu file vào thư mục mong muốn (nếu cần)
            }

            // Lưu vào cơ sở dữ liệu
            SPDao.save(existing);
            return "Cập nhật sản phẩm thành công!";
        }).orElse("Không tìm thấy sản phẩm có mã: " + sanPham.getMa());
    }

    // Hàm kiểm tra hợp lệ đầu vào
    private String validateSanPham(SanPham sanPham) {
        if (sanPham.getTensp() == null || sanPham.getTensp().trim().isEmpty()) 
            return "Tên sản phẩm không được để trống!";
        if (sanPham.getGiasp() < 0) 
            return "Giá sản phẩm không được là số âm!";
        if (sanPham.getSoluong() == null || sanPham.getSoluong() < 0) 
            return "Số lượng sản phẩm không hợp lệ!";
        if (sanPham.getThuonghieu() == null || sanPham.getThuonghieu().trim().isEmpty()) 
            return "Thương hiệu không được để trống!";
        if (sanPham.getTskt() == null || sanPham.getTskt().trim().isEmpty()) 
            return "Thông số kỹ thuật không được để trống!";
        return null; // Hợp lệ
    }

    @Override
    public List<SanPham> getAllSanPham() {
    	return SPDao.findAll(); 
    }

    // Giả lập trả về danh sách sản phẩm trên trang chủ
    @Override
    public List<SanPham> layDanhSachSanPhamTrangChu() {
        return Arrays.asList(
            new SanPham(null, null, 1, "Điện thoại A", 10000000, null, null, false),
            new SanPham(null, null, 2, "Điện thoại B", 12000000, null, null, false),
            new SanPham(null, null, 3, "Điện thoại C", 9000000, null, null, false)
        );
    }

    // Giả lập lọc sản phẩm theo loại (ví dụ: "smartphone")
    @Override
    public List<SanPham> locSanPham(String loai) {
        if ("smartphone".equals(loai)) {
            return Arrays.asList(
                new SanPham(null, null, 3, "Điện thoại C", 9000000, null, null, false)
            );
        } else if ("laptop".equals(loai)) {
            return Arrays.asList(
                new SanPham(null, null, 4, "Laptop D", 15000000, null, null, false)
            );
        }
        return Arrays.asList(); // Trả về danh sách trống nếu không tìm thấy loại
    }

    // Giả lập điều hướng tới trang tài khoản
    @Override
    public String dieuHuongTaiKhoan() {
        return "trang-tai-khoan";
    }

    // Giả lập điều hướng tới giỏ hàng
    @Override
    public String dieuHuongGioHang() {
        return "trang-gio-hang";
    }

    // Giả lập điều hướng tới chi tiết sản phẩm
    @Override
    public String dieuHuongChiTietSanPham(int maSanPham) {
        return "chi-tiet-san-pham/" + maSanPham;
    }
}
