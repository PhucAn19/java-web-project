package QLBHDT.service;

import java.util.List;


import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;
import QLBHDT.entity.TaiKhoan;

public interface TaiKhoanService {
    
    // Kiểm tra đăng nhập Admin
    String ADlog(String id, String pass);

    // Đăng ký tài khoản mới (có kiểm tra lỗi)
    String registerUser(TaiKhoan taiKhoan);
    
    // Thêm tài khoản (có kiểm tra lỗi)
    String addUser(TaiKhoan taiKhoan, MultipartFile file);

    // Cập nhật tài khoản (có kiểm tra lỗi)
    String updateUser(TaiKhoan taiKhoan, MultipartFile file);

    // Xóa tài khoản (đặt dữ liệu về rỗng thay vì xóa khỏi DB)
    String deleteUser(String ma);
    
    // Lấy danh sách tất cả tài khoản
    List<TaiKhoan> getAllUsers();
    
    // Tìm tài khoản theo mã
    TaiKhoan findByMa(String ma);
    
    TaiKhoan findByUser(String ma);

    // Tìm tài khoản theo mã hoặc tên tài khoản
    List<TaiKhoan> searchByKeyword(String keyword);
    String login(String usernameOrEmail, String matKhau);
    void logout(String usernameOrEmail);
    List<TaiKhoan> getAllTaiKhoan();
    Optional<TaiKhoan> getTaiKhoanByMa(String ma);
    TaiKhoan saveTaiKhoan(TaiKhoan taiKhoan);
    void deleteTaiKhoan(String ma);
    String changePassword(String oldPassword, String newPassword);

}
