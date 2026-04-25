package com.re.ss9.bai3.model;

public class CartItem {
    private String productId;
    private String productName;
    private double price;
    private int quantity;

    public CartItem() {}

    public CartItem(String productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}

/*
* Phân tích logic
Nguyên nhân chính khiến giỏ hàng bị trống nằm ở việc sử dụng HttpServletRequest để lưu trữ dữ liệu.

Cơ chế của Request Scope: Đối tượng HttpServletRequest chỉ có vòng đời trong duy nhất một lần gửi yêu cầu từ trình duyệt lên server. Ngay sau khi server phản hồi (response) về cho trình duyệt, đối tượng request đó sẽ bị hủy bỏ hoàn toàn.

Tác động của lệnh redirect: Khi bạn thực hiện return "redirect:/checkout", server sẽ gửi một phản hồi mã 302 yêu cầu trình duyệt gửi một Request hoàn toàn mới đến URL /checkout.

Kết quả: Vì /checkout là một Request mới, nó không hề hay biết gì về các "Attribute" bạn đã set ở Request trước đó tại /add-to-cart. Đó là lý do tại sao request.getAttribute("myCart") luôn trả về null.

Chốt lại: Lỗi nằm ở việc chọn sai phạm vi lưu trữ (Scope). Request quá ngắn ngủi, không thể dùng để duy trì trạng thái (state) giữa các trang khác nhau.
* */