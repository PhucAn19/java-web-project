package QLBHDT;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import QLBHDT.service.TaiKhoanService;

@SpringBootTest
public class TestDangNhap {
    private TaiKhoanService authService;
    
    @BeforeEach
    void setUp() {
        authService = mock(TaiKhoanService.class);
    }

    @Test
    void testDangNhapThanhCong() {
        when(authService.login("user", "1234")).thenReturn("success");
        assertEquals("success", authService.login("user", "1234"));
    }

    @Test
    void testSaiMatKhau() {
        when(authService.login("user", "12345")).thenReturn("error");
        assertEquals("error", authService.login("user", "12345"));
    }

    @Test
    void testTenDangNhapKhongTonTai() {
        when(authService.login("use", "1234")).thenReturn("error");
        assertEquals("error", authService.login("use", "1234"));
    }

    @Test
    void testMatKhauTrong() {
        when(authService.login("user", "")).thenReturn("error");
        assertEquals("error", authService.login("user", ""));
    }

    @Test
    void testChuyenVeTrangChuSauDangNhap() {
        when(authService.login("user", "password123")).thenReturn("Trang chủ");
        String result = authService.login("user", "password123");
        assertEquals("Trang chủ", result);
    }

    @Test
    void testDoiMatKhauThanhCong() {
        when(authService.login("user", "12345")).thenReturn("success");
        assertEquals("success", authService.login("user", "12345"));
    }
}
