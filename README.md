# Authentication Service

## Giới thiệu
Dự án này là một chương trình Java **mô phỏng lại quy trình và logic xác thực thông tin người dùng** (Authentication). Nó minh họa cách các thành phần cốt lõi phối hợp với nhau để xác minh danh tính người dùng mà không phụ thuộc vào framework web phức tạp.

## Chức năng mô phỏng
*   **AuthenticationManager**: Tiếp nhận yêu cầu xác thực (`Authentication` token) và điều phối.
*   **MemoryAuthenticationProvider**: Xác thực dựa trên dữ liệu lưu trong bộ nhớ (In-Memory).
*   **MemoryUserDetailsService**: Giả lập nguồn dữ liệu người dùng với danh sách tài khoản được hardcode (Ví dụ: user `john`, password `0001`).
*   **BCrypt**: Sử dụng `BCryptPasswordEncoder` để mô phỏng việc so sánh mật khẩu đã mã hóa.

## Yêu cầu hệ thống
*   Java Development Kit (JDK) 17
*   Apache Maven

## Cài đặt và Build
Để tải các thư viện phụ thuộc và biên dịch dự án:

```bash
mvn clean install
```

## Chạy ứng dụng
Có thể chạy thử bằng
```bash
mvn exec:java -Dexec.mainClass="vn.hcmut.student.App"
```