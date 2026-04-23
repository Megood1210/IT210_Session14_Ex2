Nếu không có Transaction, khi bước "Hoàn kho" bị lỗi vì không dùng Transaction nên hệ
thống đang chạy kiểu auto-commit ngầm:
*Luồng thực tế:
-Lấy Order
-Check tồn tại 
-Cập nhật:

order.setStatus("CANCELLED");
session.update(order);

nên Hibernate có thể flush xuống DB ngay lập tức

-Sang bước hoàn kho: Product product = session.get(Product.class, order.getProductId());

+Nếu order.getProductId() == null hoặc product không tồn tại thì lỗi xảy ra

-Catch exception:System.out.println(...)
+Nhưng: không rollback, không undo dữ liệu đã update trước đó

Thiệt hại thực tế:
-Kho bị thiếu hàng ảo
-Báo cáo tồn kho sai
-Có thể dẫn đến:
+Bán vượt tồn kho
+Sai lệch tài chính