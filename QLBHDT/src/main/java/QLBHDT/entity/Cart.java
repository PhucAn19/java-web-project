package QLBHDT.entity;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<CartItem> items = new ArrayList<>();

    // Lấy danh sách sản phẩm trong giỏ hàng
    public List<CartItem> getItems() {
        return items;
    }

    // Thêm sản phẩm vào giỏ hàng
    public void addItem(CartItem item) {
        for (CartItem cartItem : items) {
            if (cartItem.getProduct().getMa().equals(item.getProduct().getMa())) {
                cartItem.setQuantity(cartItem.getQuantity() + item.getQuantity());
                return;
            }
        }
        items.add(item);
    }

    // Cập nhật số lượng sản phẩm trong giỏ hàng
    public void updateItem(Long productId, int quantity) {
        for (CartItem cartItem : items) {
            if (cartItem.getProduct().getMa().equals(productId)) {
                cartItem.setQuantity(quantity);
                return;
            }
        }
    }

    // Xóa sản phẩm khỏi giỏ hàng
    public void removeItem(Long productId) {
        items.removeIf(cartItem -> cartItem.getProduct().getMa().equals(productId));
    }

    // Tính tổng tiền của giỏ hàng
    public double calculateTotal() {
        return items.stream()
                .mapToDouble(cartItem -> cartItem.getProduct().getGiasp() * cartItem.getQuantity())
                .sum();
    }

    // Xóa toàn bộ giỏ hàng (thường dùng khi thanh toán xong)
    public void clear() {
        items.clear();
    }
}
