package ra.session02;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Session02Application {
    public static void main(String[] args) {
        SpringApplication.run(Session02Application.class, args);
    }
}
// Bai1
// Nguyên nhân gốc rễ khiến client không nhận được dữ liệu JSON hợp lệ nằm ở chỗ:
// Trong phương thức getHotProducts,trả về kiểu String bằng cách gọi products.toString().
// list.toString() chỉ tạo ra một chuỗi mô tả danh sách (ví dụ: [Product@1a2b3c, Product@4d5e6f]), không phải JSON.
// Do đó, Spring Boot không thể tự động chuyển đổi danh sách Product thành JSON,
// và client nhận về dữ liệu không có cấu trúc (chuỗi text hoặc HTML lỗi).

//Bai2
//POST: Dùng để tạo mới tài nguyên. Nó không idempotent – nghĩa là nếu bạn gửi cùng một request nhiều lần, có thể tạo ra nhiều bản ghi khác nhau.
// Ví dụ: gửi nhiều lần yêu cầu đăng ký khách hàng sẽ tạo ra nhiều khách hàng trùng lặp.
//PUT: Dùng để cập nhật hoặc thay thế tài nguyên hiện có. Nó idempotent – nghĩa là nếu bạn gửi cùng một request nhiều lần,
// kết quả vẫn như nhau (không tạo thêm bản ghi mới).
//Ví dụ: cập nhật thông tin khách hàng với cùng dữ liệu nhiều lần thì bản ghi vẫn giữ nguyên.

//Bai3
//HTTP Status Codes: đóng vai trò như “ngôn ngữ chung” giữa server và client. Chúng giúp client biết chính xác kết quả của request: thành công, lỗi, không tìm thấy, quyền hạn… Nếu API chỉ trả về null hoặc {} mà không kèm status code, client
//không thể phân biệt được đó là dữ liệu rỗng hay lỗi hệ thống. Điều này làm giảm tính robust (vững chắc) của API.
//Trả về null thay vì ResponseEntity với HttpStatus.NOT_FOUND: client sẽ phải tự đoán, dễ dẫn đến xử lý sai. Ví dụ: nếu GET /items/99
//trả về {}, client có thể nghĩ item tồn tại nhưng rỗng, thay vì hiểu rằng item không tồn tại.
//Jackson Dataformat XML: Spring Boot mặc định hỗ trợ JSON. Để hỗ trợ Content Negotiation (client chọn định dạng dữ liệu qua header Accept), bạn cần thêm dependency jackson-dataformat-xml. Khi đó,
// Spring Boot có thể tự động chuyển đổi đối tượng Java sang XML nếu client gửi Accept: application/xml.
