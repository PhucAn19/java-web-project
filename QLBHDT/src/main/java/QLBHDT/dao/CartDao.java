package QLBHDT.dao;

import QLBHDT.entity.CartItem;
import QLBHDT.entity.SanPham;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Lớp CartDao quản lý giỏ hàng, cho phép thêm, cập nhật, xóa sản phẩm trong giỏ hàng.
 */
public class CartDao {
    private Map<String, CartItem> cartItems = new HashMap<>(); // Key là String thay vì Integer để tránh lỗi ép kiểu

    /**
     * Thêm sản phẩm vào giỏ hàng. Nếu sản phẩm đã có, cập nhật số lượng.
     * 
     * @param product  Sản phẩm cần thêm vào giỏ hàng
     * @param quantity Số lượng sản phẩm cần thêm
     */
    public void addToCart(SanPham product, int quantity) {
        String productId = product.getMa(); // Giữ nguyên ID dạng String
        if (cartItems.containsKey(productId)) {
            CartItem item = cartItems.get(productId);
            item.setQuantity(item.getQuantity() + quantity);
        } else {
            cartItems.put(productId, new CartItem(product, quantity));
        }
    }

    /**
     * Cập nhật số lượng của một sản phẩm trong giỏ hàng.
     * Nếu số lượng mới ≤ 0, sản phẩm sẽ bị xóa khỏi giỏ hàng.
     * 
     * @param productId ID của sản phẩm cần cập nhật
     * @param quantity  Số lượng mới
     */
    public void updateQuantity(String productId, int quantity) {
        if (cartItems.containsKey(productId)) {
            CartItem item = cartItems.get(productId);
            item.setQuantity(quantity);
            if (item.getQuantity() <= 0) {
                cartItems.remove(productId);
            }
        }
    }

    /**
     * Xóa một sản phẩm khỏi giỏ hàng theo ID.
     * 
     * @param productId ID của sản phẩm cần xóa
     */
    public void removeFromCart(String productId) {
        cartItems.remove(productId);
    }

    /**
     * Xóa toàn bộ giỏ hàng.
     */
    public void clearCart() {
        cartItems.clear();
    }

    /**
     * Lấy danh sách tất cả sản phẩm hiện có trong giỏ hàng.
     * 
     * @return Danh sách các sản phẩm trong giỏ hàng
     */
    public Collection<CartItem> getCartItems() {
        return cartItems.values();
    }

    /**
     * Tính tổng giá trị của giỏ hàng dựa trên giá từng sản phẩm và số lượng.
     * 
     * @return Tổng tiền của giỏ hàng
     */
    public double getTotalPrice() {
        return cartItems.values().stream().mapToDouble(CartItem::getTotalPrice).sum();
    }

    /**
     * Lấy tổng số lượng sản phẩm trong giỏ hàng.
     * 
     * @return Tổng số lượng sản phẩm
     */
    public int getTotalQuantity() {
        return cartItems.values().stream().mapToInt(CartItem::getQuantity).sum();
    }
}
