package QLBHDT.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "HoaDon")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HoaDon {
	@Id
    @Column(length = 50, nullable = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private String mahd;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(nullable = false)
    private Date thoigian;

    @ManyToOne
    @JoinColumn(name = "makh", nullable = false)
    private TaiKhoan khachHang; // Mã khách hàng (User)

    @ManyToOne
    @JoinColumn(name = "manv")
    private TaiKhoan nhanVien; // Mã nhân viên (Admin) (Có thể null nếu chưa có nhân viên xử lý)

    @Column(nullable = false)
    private int trangthai; // hoặc Integer trangthai nếu bạn cần giá trị null

    @PrePersist
    protected void onCreate() {
        if (thoigian == null) {
            thoigian = new Date(); // Gán thời gian mặc định khi tạo hóa đơn
        }
    }
    
    @Column(nullable = false)
    private double tonggia;
}
