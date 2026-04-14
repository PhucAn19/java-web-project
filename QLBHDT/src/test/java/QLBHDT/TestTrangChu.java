package QLBHDT;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import QLBHDT.entity.SanPham;
import QLBHDT.service.SanPhamService;

@SpringBootTest
public class TestTrangChu {
	@Autowired
    private SanPhamService SanPhamService;

    @Test
    public void testFilterSanPhamsByName() {
        String searchName = "Laptop";
        List<SanPham> filteredSanPhams = SanPhamService.locSanPham(searchName);
       
        for (SanPham SanPham : filteredSanPhams) {
            assertThat(SanPham.getTensp()).containsIgnoringCase(searchName);
        }
    }
}
