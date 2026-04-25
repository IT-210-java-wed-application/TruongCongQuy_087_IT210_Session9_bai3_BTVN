package com.re.ss9.bai3.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ThemeController {

    @GetMapping("/")
    public String showHome(
            @CookieValue(value = "theme", defaultValue = "light") String currentTheme,
            Model model
    ) {
        model.addAttribute("currentTheme", currentTheme);
        return "theme";
    }

    @PostMapping("/change-theme")
    public String changeTheme(
            @RequestParam("theme") String selectedTheme,
            HttpServletResponse response
    ) {
        Cookie themeCookie = new Cookie("theme", selectedTheme);

        themeCookie.setMaxAge(30 * 24 * 60 * 60);

        themeCookie.setHttpOnly(true);

        themeCookie.setPath("/");

        response.addCookie(themeCookie);

        return "redirect:/";
    }
}


/*
* 1. Xác định công cụ: Cookie
Tại sao dùng Cookie? Cookie được lưu trữ trực tiếp trên ổ cứng/bộ nhớ của trình duyệt. Nó có thuộc tính Max-Age (thời gian sống), cho phép dữ liệu tồn tại ngay cả khi trình duyệt đã đóng hoặc máy tính đã tắt.

Tại sao không dùng Session? Session chỉ tồn tại trong bộ nhớ RAM của Server và gắn liền với một phiên làm việc (Session ID). Khi trình duyệt đóng, Session ID bị xóa, Server không còn nhận diện được khách hàng, dẫn đến việc thiết lập bị mất.

2. Giải pháp chống XSS (Hacker nhòm ngó)
Để ngăn chặn mã độc JavaScript (document.cookie) đánh cắp hoặc sửa đổi cấu hình, chúng ta sử dụng cờ HttpOnly.

Cơ chế: Khi một Cookie được đánh dấu là HttpOnly, trình duyệt sẽ cấm hoàn toàn các đoạn mã JavaScript truy cập vào nó. Chỉ có các yêu cầu HTTP (gửi lên Server) mới mang theo Cookie này. Điều này vô hiệu hóa hoàn toàn các cuộc tấn công XSS nhắm vào việc chiếm hữu Cookie.
* */