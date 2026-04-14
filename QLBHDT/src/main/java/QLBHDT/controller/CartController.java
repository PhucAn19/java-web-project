package QLBHDT.controller;

import QLBHDT.dao.CartDao;
import QLBHDT.dao.HoaDonChiTietDao;
import QLBHDT.dao.HoaDonDao;
import QLBHDT.entity.CartItem;
import QLBHDT.entity.HoaDon;
import QLBHDT.entity.HoaDonChiTiet;
import QLBHDT.entity.SanPham;
import QLBHDT.entity.TaiKhoan;
import QLBHDT.service.CartService;
import QLBHDT.service.SanPhamServiceImpl;
import QLBHDT.service.TaiKhoanService;
import jakarta.servlet.http.HttpSession;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CartController {
    @Autowired
    private SanPhamServiceImpl sanPhamService;

    @Autowired
    private CartService cartService;

    @Autowired
    private HoaDonChiTietDao hoaDonChiTietDao;

    @Autowired
    private HoaDonDao hoaDonDao;

    @Autowired
    private TaiKhoanService taiKhoanDao;

    // ========================== Web-based Actions ==========================

    @PostMapping("/giohang/them")
    public String addToCart(@RequestParam("id") String productId, @RequestParam("quantity") int quantity) {
        SanPham product = sanPhamService.getSanPhamByMa(productId);
        if (product != null) {
            cartService.addToCart(product, quantity);
        } else {
            System.out.println("Sản phẩm không tồn tại!");
        }
        return "redirect:/giohang";
    }

    @RequestMapping("/giohang/capnhat")
    public String updateQuantity(@RequestParam("id") String productId, @RequestParam("quantity") int quantity) {
        cartService.updateQuantity(productId, quantity);
        return "redirect:/giohang";
    }

    @PostMapping("/giohang/xoa")
    public String removeFromCart(@RequestParam("id") String productId) {
        cartService.removeFromCart(productId);
        return "redirect:/giohang";
    }

    @PostMapping("/giohang/xoatatca")
    public String clearCart() {
        cartService.clearCart();
        return "redirect:/giohang";
    }

    @PostMapping("/giohang/xacnhan")
    public String xacNhanDonHang(HttpSession session, RedirectAttributes ra) {
        String user = (String) session.getAttribute("user");
        TaiKhoan tk = taiKhoanDao.findByUser(user);

        if (user == null) {
            ra.addFlashAttribute("error", "Bạn cần đăng nhập để đặt hàng!");
            return "redirect:/login";
        }

        CartDao cartDao = (CartDao) session.getAttribute("cart");
        List<CartItem> cart = (cartDao != null) ? new ArrayList<>(cartDao.getCartItems()) : new ArrayList<>();

        if (cart.isEmpty()) {
            ra.addFlashAttribute("error", "Giỏ hàng của bạn đang trống!");
            return "redirect:/giohang";
        }

        HoaDon hoaDon = new HoaDon();
        hoaDon.setKhachHang(tk);
        hoaDon.setThoigian(new Date());
        hoaDon.setTrangthai(0);
        hoaDon = hoaDonDao.save(hoaDon);

        for (CartItem item : cart) {
            HoaDonChiTiet chiTiet = new HoaDonChiTiet();
            chiTiet.setHoaDon(hoaDon);
            chiTiet.setSanPham(item.getProduct());
            chiTiet.setSoluongsp(item.getQuantity());
            chiTiet.setDongia(item.getProduct().getGiasp());
            hoaDonChiTietDao.save(chiTiet);
        }

        cartDao.clearCart();
        ra.addFlashAttribute("success", "Đơn hàng đã được xác nhận!");
        return "redirect:/giohang";
    }

    // ========================== RESTful API ==========================

    @GetMapping("/api/cart")
    @ResponseBody
    public List<CartItem> getCart(HttpSession session) {
        CartDao cartDao = (CartDao) session.getAttribute("cart");
        return (cartDao != null) ? new ArrayList<>(cartDao.getCartItems()) : new ArrayList<>();
    }

    @PostMapping("/api/cart/add")
    @ResponseBody
    public String apiAddToCart(
            @RequestParam("id") String productId,
            @RequestParam("quantity") int quantity,
            HttpSession session) {

        SanPham product = sanPhamService.getSanPhamByMa(productId);
        if (product == null) return "Sản phẩm không tồn tại";

        CartDao cartDao = (CartDao) session.getAttribute("cart");
        if (cartDao == null) {
            cartDao = new CartDao();
            session.setAttribute("cart", cartDao);
        }

        cartDao.addToCart(product, quantity);
        return "Đã thêm vào giỏ hàng";
    }

    @PutMapping("/api/cart/update")
    @ResponseBody
    public String apiUpdateCart(
            @RequestParam("id") String productId,
            @RequestParam("quantity") int quantity,
            HttpSession session) {

        CartDao cartDao = (CartDao) session.getAttribute("cart");
        if (cartDao == null) return "Giỏ hàng rỗng";

        cartDao.updateQuantity(productId, quantity);
        return "Đã cập nhật số lượng";
    }

    @DeleteMapping("/api/cart/remove")
    @ResponseBody
    public String apiRemoveItem(@RequestParam("id") String productId, HttpSession session) {
        CartDao cartDao = (CartDao) session.getAttribute("cart");
        if (cartDao == null) return "Giỏ hàng rỗng";

        cartDao.removeFromCart(productId);
        return "Đã xóa sản phẩm";
    }

    @DeleteMapping("/api/cart/clear")
    @ResponseBody
    public String apiClearCart(HttpSession session) {
        CartDao cartDao = (CartDao) session.getAttribute("cart");
        if (cartDao != null) cartDao.clearCart();
        return "Đã xóa toàn bộ giỏ hàng";
    }

    @PostMapping("/api/cart/checkout")
    @ResponseBody
    public String apiCheckout(HttpSession session) {
        String user = (String) session.getAttribute("user");
        if (user == null) return "Bạn cần đăng nhập để đặt hàng";

        TaiKhoan tk = taiKhoanDao.findByUser(user);
        CartDao cartDao = (CartDao) session.getAttribute("cart");
        List<CartItem> cart = (cartDao != null) ? new ArrayList<>(cartDao.getCartItems()) : new ArrayList<>();

        if (cart.isEmpty()) return "Giỏ hàng đang trống";

        HoaDon hoaDon = new HoaDon();
        hoaDon.setKhachHang(tk);
        hoaDon.setThoigian(new Date());
        hoaDon.setTrangthai(0);
        hoaDon = hoaDonDao.save(hoaDon);

        for (CartItem item : cart) {
            HoaDonChiTiet chiTiet = new HoaDonChiTiet();
            chiTiet.setHoaDon(hoaDon);
            chiTiet.setSanPham(item.getProduct());
            chiTiet.setSoluongsp(item.getQuantity());
            chiTiet.setDongia(item.getProduct().getGiasp());
            hoaDonChiTietDao.save(chiTiet);
        }

        cartDao.clearCart();
        return "Đặt hàng thành công!";
    }
}
