package QLBHDT.entity;

public class CartItem {
    private SanPham product;  // Thông tin sản phẩm
    private int quantity;     // Số lượng sản phẩm trong giỏ hàng

    // Constructor
    public CartItem(SanPham product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    // Getter & Setter
    public SanPham getProduct() {
        return product;
    }

    public void setProduct(SanPham product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        }
    }

    // Tính tổng giá của một loại sản phẩm trong giỏ hàng
    public double getTotalPrice() {
        return product.getGiasp() * quantity;
    }
}
