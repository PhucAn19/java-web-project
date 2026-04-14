package QLBHDT.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import QLBHDT.entity.HoaDon;


public interface HoaDonDao extends JpaRepository<HoaDon, String> {
	List<HoaDon> findByTrangthai(int trangthai);
}
