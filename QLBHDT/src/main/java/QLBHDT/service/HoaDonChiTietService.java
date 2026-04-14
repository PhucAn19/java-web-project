package QLBHDT.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import QLBHDT.entity.HoaDonChiTiet;


@Service
public interface HoaDonChiTietService {
	Page<HoaDonChiTiet> getAllHoaDonChiTiet(int page, int size);
    HoaDonChiTiet saveHoaDonChiTiet(HoaDonChiTiet hoaDonChiTiet);
    Optional<HoaDonChiTiet> findById(String mahdct);
    void deleteHoaDonChiTiet(String mahdct);
}