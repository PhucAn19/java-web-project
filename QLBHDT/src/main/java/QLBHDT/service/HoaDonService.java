package QLBHDT.service;

import java.util.List;

import java.util.Optional;

import org.springframework.data.domain.Page;

import QLBHDT.entity.HoaDon;


public interface HoaDonService {
	Page<HoaDon> getAllHoaDon(int page, int size);
    HoaDon saveHoaDon(HoaDon hoaDon);
    Optional<HoaDon> findById(String mahd);
    void deleteHoaDon(String mahd);
    List<HoaDon> searchByTrangThai(int trangthai);

}
