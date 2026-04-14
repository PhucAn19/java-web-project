package QLBHDT.service;

import QLBHDT.dao.CartDao;
import QLBHDT.dao.HoaDonChiTietDao;
import QLBHDT.dao.HoaDonDao;
import QLBHDT.entity.CartItem;
import QLBHDT.entity.HoaDon;
import QLBHDT.entity.HoaDonChiTiet;
import QLBHDT.entity.SanPham;
import QLBHDT.entity.TaiKhoan;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.servlet.http.HttpSession;

@Service
public class CartService {
    private final HttpSession session;
    
    @Autowired
    private HoaDonDao hoaDonDao;

    @Autowired
    private HoaDonChiTietDao hoaDonChiTietDao;
    
    public CartService(HttpSession session) {
        this.session = session;
    }

    private CartDao getCart() {
        CartDao cart = (CartDao) session.getAttribute("cart");
        if (cart == null) {
            cart = new CartDao();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    public void addToCart(SanPham product, int quantity) {
        getCart().addToCart(product, quantity);
    }

    public void updateQuantity(String productId, int quantity) {
        getCart().updateQuantity(productId, quantity);
    }

    public void removeFromCart(String productId) {
        getCart().removeFromCart(productId);
    }

    public void clearCart() {
        getCart().clearCart();
    }

    public List<CartItem> getCartItems() {
        return new ArrayList<>(getCart().getCartItems()); // Chuyển từ Collection -> List
    }

    public double getTotalPrice() {
        return getCart().getTotalPrice();
    }

    public int getTotalQuantity() {
        return getCart().getTotalQuantity();
    }
    
	/*
	 * public boolean xacNhanDonHang(TaiKhoan user, List<CartItem> cart) { if
	 * (cart.isEmpty()) return false;
	 * 
	 * // Tạo hóa đơn mới HoaDon hoaDon = new HoaDon(); hoaDon.setKhachHang(user);
	 * hoaDon.setThoigian(new Date());
	 * //hoaDon.setTongTien(cart.stream().mapToDouble(item ->
	 * item.getProduct().getGiasp() * item.getQuantity()).sum());
	 * 
	 * // Lưu hóa đơn vào database hoaDonDao.save(hoaDon);
	 * 
	 * // Tạo danh sách hóa đơn chi tiết for (CartItem item : cart) { HoaDonChiTiet
	 * chiTiet = new HoaDonChiTiet(); chiTiet.setHoaDon(hoaDon);
	 * chiTiet.setSanPham(item.getProduct());
	 * chiTiet.setSoluongsp(item.getQuantity());
	 * chiTiet.setDongia(item.getProduct().getGiasp());
	 * hoaDonChiTietDao.save(chiTiet); }
	 * 
	 * return true; }
	 */
    
}
