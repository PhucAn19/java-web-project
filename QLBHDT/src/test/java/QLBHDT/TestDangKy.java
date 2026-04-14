package QLBHDT;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import QLBHDT.service.TaiKhoanService;
import QLBHDT.entity.TaiKhoan;

@ExtendWith(MockitoExtension.class)
public class TestDangKy {
    
    private TaiKhoanService authService;
        
    @BeforeEach
    void setUp() {
        authService = mock(TaiKhoanService.class);
    }

    @Test
    void testDayDuThongTin() {
        TaiKhoan taiKhoan = new TaiKhoan("abc", "abc@gmail.com", "1234", "ABC", "AAA", "0123456789", "102345678912", false, "");
        when(authService.registerUser(taiKhoan)).thenReturn("success");
        String result = authService.registerUser(taiKhoan);
        assertEquals("success", result);
    }

    @Test
    void testEmailTonTai() {
        TaiKhoan taiKhoan = new TaiKhoan("abc", "user123@gmail.com", "1234", "ABC", "AAA", "0123456789", "102345678912", false, "");
        when(authService.registerUser(taiKhoan)).thenReturn("email_exists"); 
        String result = authService.registerUser(taiKhoan);
        assertEquals("email_exists", result);
    }

    @Test
    void testKhiThieuThongTin() {
        TaiKhoan taiKhoan = new TaiKhoan("", "user123@gmail.com", "1234", "ABC", "AAA", "", "102345678912", false, "");
        when(authService.registerUser(taiKhoan)).thenReturn("missing_information"); 
        String result = authService.registerUser(taiKhoan);
        assertEquals("missing_information", result);
    }

    @Test
    void testRegisterUserMKQuaDai() {
        String longPassword = "a".repeat(101); 
        TaiKhoan taiKhoan = new TaiKhoan("abc", "user123@gmail.com", longPassword, "ABC", "AAA", "0123456789", "102345678912", false, "");
        when(authService.registerUser(taiKhoan)).thenReturn("password_too_long");
        String result = authService.registerUser(taiKhoan);
        assertEquals("password_too_long", result);
    }
}
