package QLBHDT.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import QLBHDT.service.TaiKhoanService;

@RestController
@RequestMapping("/dmk")
public class DMKController {

    @Autowired
    private TaiKhoanService taiKhoanService;

    @PostMapping("/doimatkhau")
    public ResponseEntity<String> doiMatKhau(
            @RequestParam String matKhauCu,
            @RequestParam String matKhauMoi
    ) {
        Object result = taiKhoanService.changePassword(matKhauCu, matKhauMoi);

        if ("success".equals(result)) {
            return ResponseEntity.ok("Đổi mật khẩu thành công");
        }

        return ResponseEntity.badRequest().body(result.toString());
    }

}
