# Phân tích vấn đề

`@Before Advice` chỉ được thực thi trước phương thức gốc, nhưng bản thân nó không có khả năng tự động dừng luồng chạy
của chương trình.

Trong đoạn code hiện tại:

```java
System.out.println("!! TRUY CẬP BỊ TỪ CHỐI !!");
```

hệ thống chỉ in ra thông báo cảnh báo ra màn hình, sau đó luồng chương trình vẫn tiếp tục chạy xuống phương thức
`addProduct()`.

## Nguyên nhân

- `System.out.println()` chỉ là thao tác ghi log.
- Nó không tạo lỗi và cũng không làm gián đoạn execution flow.
- Vì không có exception được ném ra nên Spring AOP xem Advice đã thực thi thành công và tiếp tục gọi method gốc.

## Giải pháp

Cần ném ra `RuntimeException` hoặc `AccessDeniedException` khi user không có quyền.

Ví dụ:

```java
throw new RuntimeException("Access Denied");
```

Khi exception được ném ra:

- Luồng chương trình bị ngắt ngay lập tức.
- Phương thức gốc `addProduct()` sẽ không được thực thi.
- Đảm bảo đúng logic phân quyền của hệ thống.