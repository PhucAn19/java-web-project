package QLBHDT.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import QLBHDT.dao.SanPhamDao;
import QLBHDT.dao.TaiKhoanDao;
import QLBHDT.entity.SanPham;
import QLBHDT.entity.TaiKhoan;
import QLBHDT.service.SanPhamService;
import QLBHDT.service.ThongKeSPService;
import jakarta.mail.FetchProfile.Item;
import jakarta.servlet.http.HttpSession;

@Controller
public class AdminController {
	@Autowired
    private SanPhamDao sanPhamDao;
	
	@Autowired
    private TaiKhoanDao TKDao;
	
    // ---- Giao diện người dùng (View) ----

    @RequestMapping("/dangnhap")
    public String lo(Model model) {
        return "user/dangnhap";
    }

    @RequestMapping("/dangky")
    public String re(Model model) {
        return "user/dangky";
    }

    @GetMapping("/giohangAD")
    public String hienThiGioHang(Model model, HttpSession session) {
        List<Item> giohang = (List<Item>) session.getAttribute("giohang");
        if (giohang == null) {
            giohang = new ArrayList<>();
        }
        model.addAttribute("giohang", giohang);
        return "user/giohang";
    }

    @RequestMapping("/quenmk")
    public String pa(Model model) {
        return "user/quenmk";
    }

    @RequestMapping("/doimatkhau")
    public String rep(Model model) {
        return "user/doimk";
    }

    @RequestMapping("/dtsp")
    public String sp(Model model) {
        return "admin/doanhthusp";
    }

    @RequestMapping("/dtnd")
    public String nd(Model model) {
        return "admin/doanhthund";
    }

    @RequestMapping("/tttk")
    public String tk(Model model) {
        return "user/thongtintk";
    }

    @RequestMapping("/stt")
    public String stk(Model model) {
        return "user/suatt";
    }

    // ---- RESTful API ----

    @GetMapping("/api/giohang")
    @ResponseBody
    public ResponseEntity<List<Item>> layGioHang(HttpSession session) {
        List<Item> giohang = (List<Item>) session.getAttribute("giohang");
        if (giohang == null) {
            giohang = new ArrayList<>();
        }
        return ResponseEntity.ok(giohang);
    }

    @GetMapping("/api/taikhoan")
    @ResponseBody
    public ResponseEntity<Object> thongTinTaiKhoan(HttpSession session) {
        Object taiKhoan = session.getAttribute("user");
        if (taiKhoan == null) {
            return ResponseEntity.status(401).body("Chưa đăng nhập");
        }
        return ResponseEntity.ok(taiKhoan);
    }

    @GetMapping("/api/doanhthu/sanpham")
    public ResponseEntity<List<SanPham>> layTatCaSanPham() {
        List<SanPham> danhSachSanPham = sanPhamDao.findAll();
        return ResponseEntity.ok(danhSachSanPham);
    }

    @GetMapping("/api/doanhthu/nguoidung")
    @ResponseBody
    public ResponseEntity<List<TaiKhoan>> layTatCaNguoiDung() {
        List<TaiKhoan> danhSachNguoiDung = TKDao.findAll();
        return ResponseEntity.ok(danhSachNguoiDung);
    }


}
