package QLBHDT.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "HoaDonChiTiet")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HoaDonChiTiet {
    @Id
    @Column(length = 50, nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String mahdct;

    @ManyToOne
    @JoinColumn(name = "mahd", nullable = false)
    private HoaDon hoaDon;

    @ManyToOne
    @JoinColumn(name = "masp", nullable = false)
    private SanPham sanPham;

    @Column(nullable = false)
    private int soluongsp;

    @Column(nullable = false)
    private double dongia;
    
    public double getDongia() {
        return dongia;
    }

    public void setDongia(double dongia) {
        this.dongia = dongia;
    }
}