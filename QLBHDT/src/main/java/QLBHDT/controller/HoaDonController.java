package QLBHDT.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import QLBHDT.entity.HoaDon;
import QLBHDT.entity.HoaDonChiTiet;
import QLBHDT.service.HoaDonChiTietService;
import QLBHDT.service.HoaDonService;
import java.util.List;

@Controller
@RequestMapping("")
public class HoaDonController {

    @Autowired
    private HoaDonService hoaDonService;

    @Autowired
    private HoaDonChiTietService hoaDonChiTietService;

    @RequestMapping("/qlhd")
    public String showHoaDon(Model model, @RequestParam(defaultValue = "0") int page) {
        int size = 10; // Số lượng bản ghi mỗi trang
        Page<HoaDon> hoaDonPage = hoaDonService.getAllHoaDon(page, size);
        Page<HoaDonChiTiet> hoaDonChiTietPage = hoaDonChiTietService.getAllHoaDonChiTiet(page, size);

        model.addAttribute("hoaDons", hoaDonPage.getContent());
        model.addAttribute("hoaDonChiTiets", hoaDonChiTietPage.getContent());
        model.addAttribute("hoaDon", new HoaDon());
        model.addAttribute("hoaDonChiTiet", new HoaDonChiTiet());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", hoaDonPage.getTotalPages());

        return "admin/qlhd"; // Trỏ đến file qldon.html trong thư mục admin
    }

    @PostMapping("/save")
    public String saveHoaDon(@ModelAttribute("hoaDon") HoaDon hoaDon) {
        hoaDonService.saveHoaDon(hoaDon);
        return "redirect:/qlhd";
    }

    @GetMapping("/edit/{mahd}")
    public String editHoaDon(@PathVariable("mahd") String mahd, Model model, @RequestParam(defaultValue = "0") int page) {
        HoaDon hoaDon = hoaDonService.findById(mahd).orElse(new HoaDon());
        Page<HoaDon> hoaDonPage = hoaDonService.getAllHoaDon(page, 10);
        Page<HoaDonChiTiet> hoaDonChiTietPage = hoaDonChiTietService.getAllHoaDonChiTiet(page, 10);

        model.addAttribute("hoaDons", hoaDonPage.getContent());
        model.addAttribute("hoaDonChiTiets", hoaDonChiTietPage.getContent());
        model.addAttribute("hoaDon", hoaDon);
        model.addAttribute("hoaDonChiTiet", new HoaDonChiTiet());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", hoaDonPage.getTotalPages());

        return "admin/qlhd";
    }

    @GetMapping("/delete/{mahd}")
    public String deleteHoaDon(@PathVariable("mahd") String mahd) {
        hoaDonService.deleteHoaDon(mahd);
        return "redirect:/qlhd";
    }

    @PostMapping("/save-chi-tiet")
    public String saveHoaDonChiTiet(@ModelAttribute("hoaDonChiTiet") HoaDonChiTiet hoaDonChiTiet) {
        HoaDon hoaDon = hoaDonService.findById(hoaDonChiTiet.getHoaDon().getMahd()).orElse(null);
        if (hoaDon != null) {
            hoaDonChiTiet.setHoaDon(hoaDon);
            hoaDonChiTietService.saveHoaDonChiTiet(hoaDonChiTiet);
        }
        return "redirect:/qlhd";
    }

    @GetMapping("/edit-chi-tiet/{mahdct}")
    public String editHoaDonChiTiet(@PathVariable("mahdct") String mahdct, Model model, @RequestParam(defaultValue = "0") int page) {
        HoaDonChiTiet hoaDonChiTiet = hoaDonChiTietService.findById(mahdct).orElse(new HoaDonChiTiet());
        Page<HoaDon> hoaDonPage = hoaDonService.getAllHoaDon(page, 10);
        Page<HoaDonChiTiet> hoaDonChiTietPage = hoaDonChiTietService.getAllHoaDonChiTiet(page, 10);

        model.addAttribute("hoaDons", hoaDonPage.getContent());
        model.addAttribute("hoaDonChiTiets", hoaDonChiTietPage.getContent());
        model.addAttribute("hoaDon", new HoaDon());
        model.addAttribute("hoaDonChiTiet", hoaDonChiTiet);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", hoaDonPage.getTotalPages());

        return "admin/qlhd";
    }

    @GetMapping("/delete-chi-tiet/{mahdct}")
    public String deleteHoaDonChiTiet(@PathVariable("mahdct") String mahdct) {
        hoaDonChiTietService.deleteHoaDonChiTiet(mahdct);
        return "redirect:/qlhd";
    }

    @GetMapping("/refresh")
    public String refresh() {
        return "redirect:/qlhd";
    }

    @GetMapping("/search")
    public String searchHoaDon(@RequestParam("keyword") int trangthai, Model model, @RequestParam(defaultValue = "0") int page) {
        List<HoaDon> hoaDons = hoaDonService.searchByTrangThai(trangthai);
        Page<HoaDonChiTiet> hoaDonChiTietPage = hoaDonChiTietService.getAllHoaDonChiTiet(page, 10);

        model.addAttribute("hoaDons", hoaDons);
        model.addAttribute("hoaDonChiTiets", hoaDonChiTietPage.getContent());
        model.addAttribute("hoaDon", new HoaDon());
        model.addAttribute("hoaDonChiTiet", new HoaDonChiTiet());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", hoaDonChiTietPage.getTotalPages());

        return "admin/qlhd";
    }
//    
//    // ========================== RESTful API ==========================
//    // Lấy tất cả hóa đơn
    @GetMapping("/api/hoa-don")
    @ResponseBody
    public Page<HoaDon> getAllHoaDon(@RequestParam(defaultValue = "0") int page, 
                                      @RequestParam(defaultValue = "10") int size) {
        return hoaDonService.getAllHoaDon(page, size);
    }
//
    // Lấy hóa đơn theo mã
	@GetMapping("/api/hoa-don/{mahd}")
	@ResponseBody
	public HoaDon getHoaDonById(@PathVariable("mahd") String mahd) {
	    return hoaDonService.findById(mahd).orElse(null);
	}
//
//    // Tạo mới hóa đơn
//    @PostMapping("/api/hoa-don")
//    @ResponseBody
//    public HoaDon createHoaDon(@RequestBody HoaDon hoaDon) {
//        return hoaDonService.saveHoaDon(hoaDon);
//    }
//
//    // Cập nhật hóa đơn theo mã
//    @PutMapping("/api/hoa-don/{mahd}")
//    @ResponseBody
//    public HoaDon updateHoaDon(@PathVariable("mahd") String mahd, @RequestBody HoaDon hoaDon) {
//        HoaDon existingHoaDon = hoaDonService.findById(mahd).orElse(null);
//        if (existingHoaDon != null) {
//            existingHoaDon.setTrangthai(hoaDon.getTrangthai());
//            return hoaDonService.saveHoaDon(existingHoaDon);
//        }
//        return null;
//    }
//
//    // Xóa hóa đơn theo mã
//    @DeleteMapping("/api/hoa-don/{mahd}")
//    @ResponseBody
//    public String deleteHoaDonAPI(@PathVariable("mahd") String mahd) {
//        hoaDonService.deleteHoaDon(mahd);
//        return "Hóa đơn đã được xóa";
//    }
//
//    // Lấy tất cả chi tiết hóa đơn
    @GetMapping("/api/hoa-don-chi-tiet")
    @ResponseBody
    public List<HoaDonChiTiet> getAllHoaDonChiTiet(@RequestParam(defaultValue = "0") int page, 
                                                    @RequestParam(defaultValue = "10") int size) {
        return hoaDonChiTietService.getAllHoaDonChiTiet(page, size).getContent();  // Trả về một danh sách của HoaDonChiTiet
    }
//
//    // Lấy chi tiết hóa đơn theo mã
//    @GetMapping("/api/hoa-don-chi-tiet/{mahdct}")
//    @ResponseBody
//    public HoaDonChiTiet getHoaDonChiTietById(@PathVariable("mahdct") String mahdct) {
//        return hoaDonChiTietService.findById(mahdct).orElse(null);
//    }
//
//    // Tạo mới chi tiết hóa đơn
    @PostMapping("/api/hoa-don-chi-tiet")
    @ResponseBody
    public HoaDonChiTiet createHoaDonChiTiet(@RequestBody HoaDonChiTiet hoaDonChiTiet) {
        HoaDon hoaDon = hoaDonService.findById(hoaDonChiTiet.getHoaDon().getMahd()).orElse(null);
        if (hoaDon != null) {
            hoaDonChiTiet.setHoaDon(hoaDon);
            return hoaDonChiTietService.saveHoaDonChiTiet(hoaDonChiTiet);
        }
        return null;
    }
//
//    // Cập nhật chi tiết hóa đơn theo mã
//    @PutMapping("/api/hoa-don-chi-tiet/{mahdct}")
//    @ResponseBody
//    public HoaDonChiTiet updateHoaDonChiTiet(@PathVariable("mahdct") String mahdct, @RequestBody HoaDonChiTiet hoaDonChiTiet) {
//        HoaDonChiTiet existingHoaDonChiTiet = hoaDonChiTietService.findById(mahdct).orElse(null);
//        if (existingHoaDonChiTiet != null) {
//            existingHoaDonChiTiet.setSoluongsp(hoaDonChiTiet.getSoluongsp());
//            return hoaDonChiTietService.saveHoaDonChiTiet(existingHoaDonChiTiet);
//        }
//        return null;
//    }
//
//    // Xóa chi tiết hóa đơn theo mã
//    @DeleteMapping("/api/hoa-don-chi-tiet/{mahdct}")
//    @ResponseBody
//    public String deleteHoaDonChiTietAPI(@PathVariable("mahdct") String mahdct) {
//        hoaDonChiTietService.deleteHoaDonChiTiet(mahdct);
//        return "Chi tiết hóa đơn đã được xóa";
//    }
//
//    // Tìm kiếm hóa đơn theo trạng thái
//    @GetMapping("/api/hoa-don/search")
//    @ResponseBody
//    public List<HoaDon> searchHoaDonByTrangThai(@RequestParam("trangthai") int trangthai) {
//        return hoaDonService.searchByTrangThai(trangthai);
//    }
}