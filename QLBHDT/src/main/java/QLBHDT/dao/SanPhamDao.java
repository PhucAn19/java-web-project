package QLBHDT.dao;

import QLBHDT.entity.SanPham;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SanPhamDao extends JpaRepository<SanPham, String> {
    
    // 1. Lấy 5 sản phẩm có trạng thái true (1) và sắp xếp theo mã giảm dần
    List<SanPham> findTop4ByTrangthaiTrueOrderByMaDesc();

    // 2. Lấy ngẫu nhiên một số sản phẩm nhưng chỉ lấy sản phẩm có trạng thái 1
    @Query("SELECT sp FROM SanPham sp WHERE sp.trangthai = true ORDER BY RAND()") // Sử dụng RAND() thay vì NEWID()
    List<SanPham> findRandomActiveProducts(Pageable pageable);

    // 3. Tìm kiếm sản phẩm theo tên
    @Query("SELECT sp FROM SanPham sp WHERE LOWER(sp.tensp) LIKE LOWER(CONCAT('%', :ten, '%'))")
    List<SanPham> searchByTen(@Param("ten") String ten);
}
