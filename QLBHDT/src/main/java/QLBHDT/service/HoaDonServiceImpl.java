package QLBHDT.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import QLBHDT.dao.HoaDonDao;
import QLBHDT.entity.HoaDon;

import java.util.List;
import java.util.Optional;

@Service
public class HoaDonServiceImpl implements HoaDonService {

	@Autowired
    private HoaDonDao HDDao;

    @Override
    public Page<HoaDon> getAllHoaDon(int page, int size) {
        return HDDao.findAll(PageRequest.of(page, size));
    }

    @Override
    public HoaDon saveHoaDon(HoaDon hoaDon) {
        return HDDao.save(hoaDon);
    }

    @Override
    public Optional<HoaDon> findById(String mahd) {
        return HDDao.findById(mahd);
    }

    @Override
    public void deleteHoaDon(String mahd) {
        HDDao.deleteById(mahd);
    }

    @Override
    public List<HoaDon> searchByTrangThai(int trangthai) {
        return HDDao.findByTrangthai(trangthai);
    }

}