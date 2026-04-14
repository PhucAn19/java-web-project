package QLBHDT.controller;

import java.util.ArrayList;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import QLBHDT.entity.SanPham;
import QLBHDT.service.ParamService;
import QLBHDT.service.SanPhamServiceImpl;
import jakarta.servlet.http.HttpSession;

@Controller
public class SPController {

    @Autowired
    private SanPhamServiceImpl sp;
    
    @Autowired
    private ParamService paramService;

    @RequestMapping("/asm")
    public String homePage(Model model) {
        List<SanPham> newProducts = sp.getSanPhamTheoMaGiamDan();
        List<SanPham> randomProducts = sp.getSanPhamNgauNhien();
        model.addAttribute("newProducts", newProducts);
        model.addAttribute("randomProducts", randomProducts);
        return "user/UShome";
    }
    
    @RequestMapping("/qlsp")
    public String qlsp(Model model) {
        List<SanPham> danhSachSanPham = sp.getAllSanPham();
        model.addAttribute("danhSachSanPham", danhSachSanPham);
        model.addAttribute("sanPhamMoi", new SanPham());
        return "admin/qlsp";
    }
    
    @PostMapping("/qlsp/add")
    public String addProduct(@ModelAttribute SanPham sanPham, 
                             @RequestParam(value = "file", required = false) MultipartFile file, 
                             RedirectAttributes redirectAttributes) {
        String fileName = (file != null && !file.isEmpty()) ? paramService.save(file, "Picture").getName() : null;
        sanPham.setHinhanh(fileName);
        
        String message = sp.themSanPham(sanPham, file);
        redirectAttributes.addFlashAttribute("error", message);
        return "redirect:/qlsp";
    }
    
    @PostMapping("/qlsp/update")
    public String updateProduct(@ModelAttribute SanPham sanPham,
                                @RequestParam(value = "file", required = false) MultipartFile file,
                                RedirectAttributes redirectAttributes) {
        String fileName = (file != null && !file.isEmpty()) ? paramService.save(file, "Picture").getName() : null;
        sanPham.setHinhanh(fileName);
        
        String message = sp.capNhatSanPham(sanPham, file);
        redirectAttributes.addFlashAttribute("error", message);
        return "redirect:/qlsp";
    }
    
    @GetMapping("/qlsp/delete/{ma}")
    public String deleteProduct(@PathVariable String ma, RedirectAttributes redirectAttributes) {
        String message = sp.xoaSanPham(ma);
        redirectAttributes.addFlashAttribute("error", message);
        return "redirect:/qlsp";
    }
    
    @GetMapping("/qlsp/edit/{ma}")
    public String editProduct(@PathVariable("ma") String ma, Model model) {
        SanPham sanPham = sp.getSanPhamByMa(ma);
        if (sanPham != null) {
            model.addAttribute("sanPhamMoi", sanPham);
        } else {
            model.addAttribute("sanPhamMoi", new SanPham());
            model.addAttribute("error", "Không tìm thấy sản phẩm có mã: " + ma);
        }
        model.addAttribute("danhSachSanPham", sp.getAllSanPham());
        return "admin/qlsp";
    }
    
    @PostMapping("/them-vao-gio")
    public String themVaoGio(@RequestParam("sanPhamId") Long sanPhamId,
                             HttpSession session, RedirectAttributes redirectAttributes) {
        // Lấy danh sách giỏ hàng từ session (hoặc khởi tạo mới nếu chưa có)
        List<Long> gioHang = (List<Long>) session.getAttribute("gioHang");
        if (gioHang == null) {
            gioHang = new ArrayList<>();
        }
        
        // Thêm sản phẩm vào giỏ hàng
        gioHang.add(sanPhamId);
        session.setAttribute("gioHang", gioHang);
        
        // Thông báo thành công
        redirectAttributes.addFlashAttribute("message", "Sản phẩm đã thêm vào giỏ hàng!");
        
        // Quay lại trang trước đó
        return "redirect:/asm";
    }

//    @GetMapping("/ChiTiet")
//    public String chiTiet(@RequestParam(value = "id", required = false) String id, Model model) {
//        if (id == null || id.isEmpty()) {
//            return "redirect:/sanpham"; // Nếu không có id, chuyển về trang danh sách sản phẩm
//        }
//        SanPham sanPham = sp.getSanPhamByMa(id);
//        if (sanPham == null) {
//            return "redirect:/404"; // Nếu không tìm thấy sản phẩm, chuyển đến trang lỗi
//        }
//        model.addAttribute("sanPham", sanPham);
//        return "user/chitietsp"; // Đúng tên file, không cần .html
//    }

	
}
