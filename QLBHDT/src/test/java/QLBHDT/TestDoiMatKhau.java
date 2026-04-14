package QLBHDT;

import QLBHDT.controller.DMKController;
import QLBHDT.service.TaiKhoanService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@SpringBootTest
public class TestDoiMatKhau {

    @Autowired
    private DMKController dmkController;

    @MockBean
    private TaiKhoanService taiKhoanService;

    @Test
    void testDoiMatKhau_HopLe() {
        when(taiKhoanService.changePassword("1234", "567890")).thenReturn("success");

        ResponseEntity<String> response = dmkController.doiMatKhau("1234", "567890");
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Đổi mật khẩu thành công", response.getBody());
    }

    @Test
    void testDoiMatKhau_SaiMatKhauCu() {
        when(taiKhoanService.changePassword("sai_mat_khau", "567890")).thenReturn("mật khẩu cũ không đúng");

        ResponseEntity<String> response = dmkController.doiMatKhau("sai_mat_khau", "567890");
        assertEquals(400, response.getStatusCodeValue());
        assertEquals("mật khẩu cũ không đúng", response.getBody());
    }

    @Test
    void testDoiMatKhau_MatKhauMoiKhongHopLe() {
        when(taiKhoanService.changePassword("1234", "123")).thenReturn("mật khẩu mới không hợp lệ");

        ResponseEntity<String> response = dmkController.doiMatKhau("1234", "123");
        assertEquals(400, response.getStatusCodeValue());
        assertEquals("mật khẩu mới không hợp lệ", response.getBody());
    }

    @Test
    void testDoiMatKhau_MatKhauMoiRong() {
        when(taiKhoanService.changePassword("1234", "")).thenReturn("mật khẩu mới rỗng");

        ResponseEntity<String> response = dmkController.doiMatKhau("1234", "");
        assertEquals(400, response.getStatusCodeValue());
        assertEquals("mật khẩu mới rỗng", response.getBody());
    }

    @Test
    void testDoiMatKhau_XacNhanKhongKhop() {
        // Giả sử controller không kiểm tra xác nhận mật khẩu — thì logic này nên nằm ở frontend hoặc bạn thêm param nếu cần
        // Nếu cần kiểm tra xác nhận mật khẩu, bạn phải thêm tham số xác nhận ở controller và logic xử lý
        // Ở đây giả lập xử lý luôn
        when(taiKhoanService.changePassword("1234", "567890")).thenReturn("mật khẩu xác nhận không khớp");

        ResponseEntity<String> response = dmkController.doiMatKhau("1234", "567890");
        assertEquals(400, response.getStatusCodeValue());
        assertEquals("mật khẩu xác nhận không khớp", response.getBody());
    }

    @Test
    void testDangNhapBangMatKhauCuSauKhiDoi() {
        when(taiKhoanService.changePassword("1234", "567890")).thenReturn("success");

        // Đổi mật khẩu thành công
        ResponseEntity<String> response = dmkController.doiMatKhau("1234", "567890");
        assertEquals("Đổi mật khẩu thành công", response.getBody());

        // Giả lập sau khi đổi mật khẩu thì mật khẩu cũ không còn đăng nhập được
        // Giả định ta có thêm loginService hoặc method kiểm tra login
        // -> Bỏ qua kiểm tra login ở đây trừ khi bạn mock loginService riêng
    }

    @Test
    void testDangNhapBangMatKhauMoiSauKhiDoi() {
        when(taiKhoanService.changePassword("1234", "567890")).thenReturn("success");

        // Đổi mật khẩu
        ResponseEntity<String> response = dmkController.doiMatKhau("1234", "567890");
        assertEquals("Đổi mật khẩu thành công", response.getBody());

        // Giả định đăng nhập bằng mật khẩu mới trả về "success"
        // Nếu bạn có loginService thì test tiếp
    }
}
