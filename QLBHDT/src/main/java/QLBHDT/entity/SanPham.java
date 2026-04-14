package QLBHDT.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "SanPham")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SanPham {
    @Id
    @Column(length = 50, nullable = false, unique = true)
    private String ma;

    @Column(nullable = false, length = 255)
    private String tensp;

    @Column(nullable = false)
    private double giasp; // Chuyển từ BigDecimal sang double

    @Column(length = 255)
    private String thuonghieu;

    @Column(nullable = false)
    private Integer soluong;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    private String tskt; // Thông số kỹ thuật của sản phẩm

    @Column(columnDefinition = "NVARCHAR(255)")
    private String hinhanh; // Lưu đường dẫn ảnh

    @Column(nullable = false, columnDefinition = "BIT")
    private boolean trangthai = true; // true: Đang bán, false: Ngừng bán

    @PrePersist
    protected void prePersist() {
        if (!trangthai) {
            trangthai = true; // Mặc định khi tạo mới sẽ là Đang bán (true)
        }
    }
}
