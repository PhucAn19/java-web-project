package QLBHDT.service;

import java.util.List;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import QLBHDT.dao.HoaDonChiTietDao;

@Service
public class ThongKeSPService {
    private final HoaDonChiTietDao hoaDonChiTietRepository;

    // Constructor hợp lệ
    @Autowired
    public ThongKeSPService(HoaDonChiTietDao hoaDonChiTietRepository) {
        this.hoaDonChiTietRepository = hoaDonChiTietRepository;
    }

    public List<Object[]> getThongKeSanPham() {
        return hoaDonChiTietRepository.getThongKeSanPham();
    }
}
