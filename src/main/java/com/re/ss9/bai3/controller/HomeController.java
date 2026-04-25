package com.re.ss9.bai3.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String homePage(
            @CookieValue(value = "guest_name", defaultValue = "Khách lạ") String guestName,
            Model model
    ) {
        String message;
        if (guestName.equals("Khách lạ")) {
            message = "Chào khách lạ!";
        } else {
            message = "Chào mừng " + guestName + " trở lại!";
        }

        model.addAttribute("msg", message);
        return "home-page";
    }

    // 2. API giả lập để Test - Dùng để set Cookie vào trình duyệt
    // Truy cập: /set-cookie?name=NguyenVanA
    @GetMapping("/set-cookie")
    public String setCookie(@RequestParam("name") String name, HttpServletResponse response) {
        // Tạo cookie mới
        Cookie cookie = new Cookie("guest_name", name);
        cookie.setMaxAge(24 * 60 * 60);
        cookie.setPath("/");

        response.addCookie(cookie);

        return "redirect:/home";
    }

    @GetMapping("/clear-cookie")
    public String clearCookie(HttpServletResponse response) {
        Cookie cookie = new Cookie("guest_name", "");
        cookie.setMaxAge(0); // Xóa ngay lập tức
        cookie.setPath("/");
        response.addCookie(cookie);
        return "redirect:/home";
    }
}

/*
* Phần 1: Phân tích logic
Lý do đoạn check if (guestName == null) của bạn Fresher trở nên vô dụng là vì cơ chế xử lý tham số của Spring Framework:

Tính bắt buộc mặc định: Theo mặc định, annotation @CookieValue hiểu rằng Cookie đó bắt buộc (required = true) phải tồn tại trong Request gửi lên.

Thứ tự thực hiện: Khi trình duyệt gửi yêu cầu đến /home, Spring sẽ quét các tham số của hàm homePage. Nó thấy bạn cần guest_name, nó lục tìm trong Header của Request nhưng không thấy.

Ngắt quãng luồng chạy: Ngay lập tức, Spring "nổi giận" và ném ra một MissingRequestCookieException. Luồng xử lý bị chặn đứng ngay tại đây và trả về lỗi 400 Bad Request cho khách hàng.

Hệ quả: Code của bạn chưa kịp chạy vào đến dòng lệnh đầu tiên bên trong hàm (if), nên việc kiểm tra null ở đó chẳng khác nào "mất bò mới lo làm chuồng".
* */