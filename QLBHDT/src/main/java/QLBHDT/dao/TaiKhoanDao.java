package QLBHDT.dao;

import org.springframework.data.jpa.repository.JpaRepository;


import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import QLBHDT.entity.TaiKhoan;

public interface TaiKhoanDao extends JpaRepository<TaiKhoan, String> {
    
    // Tìm tài khoản admin theo mã
    Optional<TaiKhoan> findByMaAndVaitro(String ma, boolean vaitro);

    // Tìm tài khoản theo email
    Optional<TaiKhoan> findByEmail(String email);
    
    // Tìm kiếm tài khoản theo mã hoặc họ tên
    @Query("SELECT t FROM TaiKhoan t WHERE t.ma LIKE %:keyword% OR t.hoten LIKE %:keyword%")
    List<TaiKhoan> searchByKeyword(@Param("keyword") String keyword);
    
    Optional<TaiKhoan> findByMa(String ma);
}
