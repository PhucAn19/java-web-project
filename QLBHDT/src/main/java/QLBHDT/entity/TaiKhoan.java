package QLBHDT.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TaiKhoan")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaiKhoan {
    @Id
    private String ma;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String matkhau;

    @Column(nullable = false)
    private String hoten;

    private String diachi;
    private String sdt;
    private String cccd;

    @Column(nullable = false)
    private boolean vaitro; // true: Admin, false: User

    @Column(length = 255) // Giới hạn đường dẫn hình ảnh
    private String hinhanh;

	@Override
	public String toString() {
		return "TaiKhoan [ma=" + ma + ", email=" + email + ", matkhau=" + matkhau + ", hoten=" + hoten + ", diachi="
				+ diachi + ", sdt=" + sdt + ", cccd=" + cccd + ", vaitro=" + vaitro + ", hinhanh=" + hinhanh + "]";
	}

	public Object getVaitro() {
		return vaitro;
	}

	public boolean isVaitro() {
		return vaitro;
	}
    
    
}
