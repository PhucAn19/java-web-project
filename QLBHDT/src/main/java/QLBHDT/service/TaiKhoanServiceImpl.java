package QLBHDT.service;

import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;
import QLBHDT.dao.TaiKhoanDao;
import QLBHDT.entity.TaiKhoan;

@Service
public class TaiKhoanServiceImpl implements TaiKhoanService {
    
    @Autowired
    private TaiKhoanDao TKDao;

    @Override
    public String ADlog(String ma, String mk) {
        Optional<TaiKhoan> tkOpt = TKDao.findByMaAndVaitro(ma, true);

        if (tkOpt.isEmpty()) {
            return "Không có tài khoản này!";
        }

        TaiKhoan tk = tkOpt.get();

        // So sánh mật khẩu trực tiếp (không mã hóa)
        if (!mk.equals(tk.getMatkhau())) {
            return "Mật khẩu không chính xác!";
        }

        return "Đăng nhập Admin thành công!";
    }

    @Override
    public String registerUser(TaiKhoan dto) {
        if (dto.getMa() == null || dto.getMa().isEmpty() ||
            dto.getEmail() == null || dto.getEmail().isEmpty() ||
            dto.getMatkhau() == null || dto.getMatkhau().isEmpty()) {
            return "Vui lòng điền đầy đủ thông tin!";
        }

        if (TKDao.findById(dto.getMa()).orElse(null) != null) return "Mã tài khoản đã tồn tại!";
        if (TKDao.findByEmail(dto.getEmail()).orElse(null) != null) return "Email đã được sử dụng!";

        TaiKhoan taiKhoan = new TaiKhoan(dto.getMa(), dto.getEmail(), dto.getMatkhau(), dto.getHoten(),
                                         dto.getDiachi(), dto.getSdt(), dto.getCccd(), false, null);
        TKDao.save(taiKhoan);
        return "Đăng ký tài khoản thành công!";
    }

    @Override
    public String addUser(TaiKhoan dto, MultipartFile file) {
        // Kiểm tra hợp lệ
        String validationMessage = validateNewUser(dto);
        if (validationMessage != null) return validationMessage;

        // Xử lý lưu ảnh nếu có
        if (file != null && !file.isEmpty()) {
            dto.setHinhanh(file.getOriginalFilename());
        }

        // Lưu tài khoản vào cơ sở dữ liệu
        TKDao.save(dto);
        return "Thêm tài khoản thành công!";
    }

    // Phương thức kiểm tra hợp lệ
    private String validateNewUser(TaiKhoan dto) {
        if (dto.getMa() == null || dto.getMa().isEmpty()) return "Mã tài khoản không được để trống!";
        if (TKDao.existsById(dto.getMa())) return "Mã tài khoản đã tồn tại!";
        if (dto.getEmail() == null || !dto.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) return "Email không hợp lệ!";
        if (dto.getMatkhau() == null || dto.getMatkhau().length() < 6) return "Mật khẩu phải có ít nhất 6 ký tự!";
        return null; // Hợp lệ
    }


    @Override
    public String updateUser(TaiKhoan dto, MultipartFile file) {
        // Kiểm tra hợp lệ
        String validationMessage = validateUser(dto);
        if (validationMessage != null) return validationMessage;

        return TKDao.findById(dto.getMa()).map(existing -> {
            // Cập nhật thông tin
            existing.setEmail(dto.getEmail());
            existing.setMatkhau(dto.getMatkhau());
            existing.setHoten(dto.getHoten());
            existing.setDiachi(dto.getDiachi());
            existing.setSdt(dto.getSdt());
            existing.setCccd(dto.getCccd());
            existing.setVaitro(dto.isVaitro());

            // Xử lý lưu ảnh mới nếu có
            if (file != null && !file.isEmpty()) {
                existing.setHinhanh(file.getOriginalFilename());
            }

            // Lưu vào cơ sở dữ liệu
            TKDao.save(existing);
            return "Cập nhật tài khoản thành công!";
        }).orElse("Không tìm thấy tài khoản!");
    }

    // Hàm kiểm tra hợp lệ đầu vào
    private String validateUser(TaiKhoan dto) {
        if (dto.getEmail() == null || !dto.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) 
            return "Email không hợp lệ!";
        if (dto.getMatkhau() == null || dto.getMatkhau().length() < 6) 
            return "Mật khẩu phải có ít nhất 6 ký tự!";
        return null; // Hợp lệ
    }



    @Override
    public String deleteUser(String ma) {
        return TKDao.findById(ma).map(existing -> {
            // Xóa thông tin nhưng giữ lại mã tài khoản
            existing.setEmail("");
            existing.setMatkhau("");
            existing.setHoten("");
            existing.setDiachi("");
            existing.setSdt("");
            existing.setCccd("");
            existing.setHinhanh("");

            TKDao.save(existing);
            return "Tài khoản đã được xóa (dữ liệu đặt về rỗng)!";
        }).orElse("Không tìm thấy tài khoản!");
    }

    @Override
    public List<TaiKhoan> getAllUsers() {
        return TKDao.findAll();
    }
    
    @Override
    public TaiKhoan findByMa(String ma) {
        return TKDao.findById(ma).orElse(null);
    }
    
    @Override
    public List<TaiKhoan> searchByKeyword(String keyword) {
        return TKDao.searchByKeyword(keyword);
    }

    
    @Autowired
    private TaiKhoanDao taiKhoanDao;

    @Override
    public String login(String usernameOrEmail, String matKhau) {
        Optional<TaiKhoan> taiKhoan = taiKhoanDao.findByMa(usernameOrEmail);
        if (!taiKhoan.isPresent()) {
            taiKhoan = taiKhoanDao.findByEmail(usernameOrEmail);
        }
        if (taiKhoan.isPresent() && taiKhoan.get().getMatkhau().equals(matKhau)) {
            return taiKhoan.get().isVaitro() ? "Admin login thành công" : "User login thành công";
        }
        return "Sai tài khoản hoặc mật khẩu";
    }

    @Override
    public void logout(String usernameOrEmail) {
        // Không cần logic phức tạp ở đây, logout được xử lý ở controller bằng cách xóa session
    }

    @Override
    public List<TaiKhoan> getAllTaiKhoan() {
        return taiKhoanDao.findAll();
    }

    @Override
    public Optional<TaiKhoan> getTaiKhoanByMa(String ma) {
        return taiKhoanDao.findByMa(ma);
    }

    @Override
    public TaiKhoan saveTaiKhoan(TaiKhoan taiKhoan) {
        return taiKhoanDao.save(taiKhoan);
    }

    @Override
    public void deleteTaiKhoan(String ma) {
        taiKhoanDao.deleteById(ma);
    }

	@Override
	public TaiKhoan findByUser(String ma) {
		return TKDao.findById(ma).orElse(null);
	}

	@Override
    public String changePassword(String oldPassword, String newPassword) {
        String currentPassword = getCurrentUserPassword();  // Giả lập
        
        if (!oldPassword.equals(currentPassword)) {
            return "mật khẩu cũ không đúng";
        }

        if (newPassword == null || newPassword.isEmpty()) {
            return "mật khẩu mới rỗng";
        }

        if (newPassword.length() < 6) {
            return "mật khẩu mới không hợp lệ";
        }

        boolean updateSuccessful = updatePasswordInDatabase(newPassword);
        return updateSuccessful ? "success" : "cập nhật mật khẩu thất bại";
    }

    // Placeholder giả định
    private String getCurrentUserPassword() {
        // TODO: Lấy mật khẩu người dùng hiện tại từ session hoặc security context
        return "1234";  // Giả lập
    }

    private boolean updatePasswordInDatabase(String newPassword) {
        // TODO: Lưu mật khẩu mới vào CSDL
        return true;  // Giả lập
    }



}
