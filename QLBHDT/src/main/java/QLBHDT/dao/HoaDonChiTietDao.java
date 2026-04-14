package QLBHDT.dao;

import java.util.List;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import QLBHDT.entity.HoaDonChiTiet;

@Repository
public interface HoaDonChiTietDao extends JpaRepository<HoaDonChiTiet, String> {
	List<HoaDonChiTiet> findByHoaDon_Mahd(String mahd);
    List<HoaDonChiTiet> findBySanPham_Ma(String masp);
    
    @Query("SELECT sp.ma, sp.tensp, sp.giasp, COALESCE(SUM(hdct.soluongsp * hdct.dongia), 0) AS tong_gia " +
    	       "FROM SanPham sp LEFT JOIN HoaDonChiTiet hdct ON sp.ma = hdct.sanPham.ma " +
    	       "GROUP BY sp.ma, sp.tensp, sp.giasp " +
    	       "ORDER BY tong_gia DESC")
    	List<Object[]> getThongKeSanPham();

}
