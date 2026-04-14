package QLBHDT.controller;

import java.util.List;



import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import QLBHDT.service.ThongKeSPService;

@Controller
public class TKSPController {
    private final ThongKeSPService sanPhamService;

    public TKSPController(ThongKeSPService sanPhamService) {
        this.sanPhamService = sanPhamService;
    }

    @GetMapping("/tksanpham")
    public String thongKeSanPham(Model model) {
        List<Object[]> thongKeList = sanPhamService.getThongKeSanPham();
        model.addAttribute("thongKeList", thongKeList);
        return "/admin/tksp";
    }
}