package QLBHDT.controller;

import QLBHDT.entity.CartItem;
import QLBHDT.entity.SanPham;

import QLBHDT.entity.TaiKhoan;
import QLBHDT.service.CartService;
import QLBHDT.service.SanPhamServiceImpl;
import QLBHDT.service.TaiKhoanService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Controller
public class MainController {

    @Autowired
    private SanPhamServiceImpl sp;

    @Autowired
    private TaiKhoanService taiKhoanService;

    private static final long SESSION_TIMEOUT = 120; // Thời gian hết hạn session (phút)

    // Hiển thị trang đăng nhập chung
    @GetMapping("/dangnhap")
    public String showLoginPage(Model model) {
        model.addAttribute("taiKhoan", new TaiKhoan());
        return "user/dangnhap"; // Trả về trang đăng nhập chung
    }

    // Xử lý đăng nhập cho cả Admin và User
    @PostMapping("/doLogin")
    public String login(@RequestParam("usernameOrEmail") String usernameOrEmail,
                        @RequestParam("matkhau") String matkhau,
                        HttpServletRequest request, Model model) {
        String result = taiKhoanService.login(usernameOrEmail, matkhau);

        if (result.contains("thành công")) {
            HttpSession session = request.getSession();
            session.setAttribute("user", usernameOrEmail);
            session.setAttribute("sessionStartTime", LocalDateTime.now());

            return result.contains("Admin") ? "redirect:/ASMadhome" : "redirect:/userhome";
        }

        model.addAttribute("error", result);
        model.addAttribute("taiKhoan", new TaiKhoan());
        return "dangnhap";
    }

    // Đăng xuất cho cả Admin và User → chuyển về trang đăng nhập
    @RequestMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return "redirect:/dangnhap";
    }

    // Kiểm tra session hết hạn
    private boolean isSessionExpired(HttpSession session) {
        LocalDateTime sessionStartTime = (LocalDateTime) session.getAttribute("sessionStartTime");
        if (sessionStartTime == null) {
            return true; // Không có thời gian đăng nhập -> hết hạn
        }
        long minutesElapsed = ChronoUnit.MINUTES.between(sessionStartTime, LocalDateTime.now());
        return minutesElapsed >= SESSION_TIMEOUT;
    }

    // Trang Admin Home
    @GetMapping("/ASMadhome")
    public String adminHome(HttpServletRequest request, Model model) {
        HttpSession session = request.getSession(false);
        if (session == null || isSessionExpired(session)) {
            return "redirect:/dangnhap?sessionExpired=true";
        }
        model.addAttribute("username", session.getAttribute("user"));
        model.addAttribute("isLoggedIn", true);
        return "admin/doanhthund";
    }

    // Trang User Home
    @GetMapping("/userhome")
    public String userHome(HttpServletRequest request, Model model) {
        HttpSession session = request.getSession(false);
        if (session == null || isSessionExpired(session)) {
            return "redirect:/dangnhap?sessionExpired=true";
        }
        List<SanPham> newProducts = sp.getSanPhamTheoMaGiamDan();
        List<SanPham> randomProducts = sp.getSanPhamNgauNhien();
        model.addAttribute("newProducts", newProducts);
        model.addAttribute("randomProducts", randomProducts);
        model.addAttribute("username", session.getAttribute("user"));
        model.addAttribute("isLoggedIn", true);
        return "user/UShome";
    }
    
    @Autowired
    private CartService cartService;
    
    // Hiển thị giỏ hàng
    @RequestMapping("/giohang")
    public String showCart(HttpServletRequest request, Model model) {
    	HttpSession session = request.getSession(false);
        if (session == null || isSessionExpired(session)) {
            return "redirect:/dangnhap?sessionExpired=true";
        }
        List<CartItem> cartItems = new ArrayList<>(cartService.getCartItems()); // Chuyển thành List
        System.out.println(cartItems);
        model.addAttribute("cart", cartItems); 
        model.addAttribute("totalPrice", cartService.getTotalPrice());
        
        model.addAttribute("username", session.getAttribute("user"));
        model.addAttribute("isLoggedIn", true);
        
        return "user/giohang";
    }
    
    @GetMapping("/ChiTiet")
    public String chiTiet(@RequestParam(value = "id", required = false) String id, Model model, HttpServletRequest request) {
    	HttpSession session = request.getSession(false);
        if (session == null || isSessionExpired(session)) {
            return "redirect:/dangnhap?sessionExpired=true";
        }
        
        if (id == null || id.isEmpty()) {
            return "redirect:/sanpham"; // Nếu không có id, chuyển về trang danh sách sản phẩm
        }
        SanPham sanPham = sp.getSanPhamByMa(id);
        if (sanPham == null) {
            return "redirect:/404"; // Nếu không tìm thấy sản phẩm, chuyển đến trang lỗi
        }
        model.addAttribute("sanPham", sanPham);
        
        model.addAttribute("username", session.getAttribute("user"));
        model.addAttribute("isLoggedIn", true);
        
        return "user/chitietsp"; // Đúng tên file, không cần .html
    }

    // Xử lý đăng ký tài khoản
    @RequestMapping("/register")
    public String registerUser(@ModelAttribute TaiKhoan user, RedirectAttributes redirectAttributes) {
        String result = taiKhoanService.registerUser(user);

        redirectAttributes.addFlashAttribute("message", result);
        redirectAttributes.addFlashAttribute("alertClass",
                result.contains("tồn tại") || result.contains("không được") ? "alert-danger" : "alert-success");

        return "redirect:/dangky"; // Chuyển về trang đăng ký
    }
}
