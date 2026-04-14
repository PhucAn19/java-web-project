package QLBHDT.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import QLBHDT.dao.HoaDonChiTietDao;
import QLBHDT.entity.HoaDonChiTiet;

import java.util.Optional;

@Service
public class HoaDonChiTietServiceImpl implements HoaDonChiTietService {

	@Autowired
    private HoaDonChiTietDao hoaDonChiTietRepository;

    @Override
    public Page<HoaDonChiTiet> getAllHoaDonChiTiet(int page, int size) {
        return hoaDonChiTietRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public HoaDonChiTiet saveHoaDonChiTiet(HoaDonChiTiet hoaDonChiTiet) {
        return hoaDonChiTietRepository.save(hoaDonChiTiet);
    }

    @Override
    public Optional<HoaDonChiTiet> findById(String mahdct) {
        return hoaDonChiTietRepository.findById(mahdct);
    }

    @Override
    public void deleteHoaDonChiTiet(String mahdct) {
        hoaDonChiTietRepository.deleteById(mahdct);
    }
}