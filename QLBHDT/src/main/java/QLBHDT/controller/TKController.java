package QLBHDT.controller;

import java.util.List;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import QLBHDT.entity.TaiKhoan;
import QLBHDT.service.ParamService;
import QLBHDT.service.TaiKhoanService;


@Controller
public class TKController {

    @Autowired
    private TaiKhoanService tk;
    
    @Autowired
    private ParamService Param;

    @RequestMapping("/qlnd")
    public String qlnd(Model model) {
        List<TaiKhoan> danhSachTaiKhoan = tk.getAllUsers();
        model.addAttribute("danhSachTaiKhoan", danhSachTaiKhoan);
        model.addAttribute("taiKhoanMoi", new TaiKhoan());
        return "admin/qlnd"; // Cập nhật đường dẫn để phù hợp với thư mục chứa file
    }

    @RequestMapping("/qlnd/add")
    public String addUser(@ModelAttribute TaiKhoan taiKhoan, 
                          @RequestParam(value = "file", required = false) MultipartFile file, 
                          RedirectAttributes redirectAttributes) {
        String fileName = (file != null && !file.isEmpty()) ? Param.save(file, "Picture").getName() : null;
        taiKhoan.setHinhanh(fileName);

        String message = tk.addUser(taiKhoan, file);
        redirectAttributes.addFlashAttribute("error", message); // Dùng flash attribute

        return "redirect:/qlnd";
    }


    @PostMapping("/qlnd/update")
    public String updateUser(@RequestParam("ma") String ma, 
                             @RequestParam("email") String email,
                             @RequestParam("matkhau") String matkhau,
                             @RequestParam("hoten") String hoten,
                             @RequestParam("diachi") String diachi,
                             @RequestParam("sdt") String sdt,
                             @RequestParam("cccd") String cccd,
                             @RequestParam("vaitro") boolean vaitro,
                             @RequestParam(value = "hinhanh", required = false) MultipartFile file,
                             RedirectAttributes redirectAttributes) {
        String fileName = (file != null && !file.isEmpty()) ? Param.save(file, "Picture").getName() : null;

        TaiKhoan taiKhoan = new TaiKhoan(ma, email, matkhau, hoten, diachi, sdt, cccd, vaitro, fileName);

        String message = tk.updateUser(taiKhoan, file);
        redirectAttributes.addFlashAttribute("error", message); // Giữ lỗi sau redirect

        return "redirect:/qlnd";
    }


    // Xóa người dùng (đặt về rỗng)
    @RequestMapping("/qlnd/delete/{ma}")
    public String deleteUser(@PathVariable String ma, Model model) {
        String message = tk.deleteUser(ma);
        model.addAttribute("message", message);
        return "redirect:/qlnd";
    }

    // Làm mới form
    @GetMapping("/qlnd/reset")
    public String resetForm(Model model) {
        model.addAttribute("taiKhoanMoi", new TaiKhoan()); // Reset dữ liệu trên form
        return "redirect:/qlnd";
    }

    // Chỉnh sửa người dùng
    @RequestMapping("/qlnd/edit/{ma}")
    public String editUser(@PathVariable("ma") String ma, Model model) {
        TaiKhoan taiKhoan = tk.findByMa(ma); // Lấy thông tin người dùng theo mã tài khoản
        if (taiKhoan != null) {
            model.addAttribute("taiKhoanMoi", taiKhoan); // Đổ dữ liệu lên form
        } else {
            model.addAttribute("taiKhoanMoi", new TaiKhoan()); // Nếu không tìm thấy, tạo mới
            model.addAttribute("error", "Không tìm thấy tài khoản có mã: " + ma);
        }
        model.addAttribute("danhSachTaiKhoan", tk.getAllUsers()); // Giữ nguyên danh sách
        return "admin/qlnd"; // Trả về trang quản lý người dùng
    }
    
    @GetMapping("/qlnd/search")
    public String searchUser(@RequestParam("keyword") String keyword, Model model) {
        List<TaiKhoan> danhSachTaiKhoan = tk.searchByKeyword(keyword);
        model.addAttribute("danhSachTaiKhoan", danhSachTaiKhoan);
        model.addAttribute("taiKhoanMoi", new TaiKhoan());
        return "admin/qlnd";
    }

    
}
