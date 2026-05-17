package ra.session02.controller;

import org.springframework.web.bind.annotation.*;
import ra.session02.model.entity.Product;
import ra.session02.payload.ApiDataResponse;
import ra.session02.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/hot")
    public ApiDataResponse<List<Product>> getHotProducts() {
        return new ApiDataResponse<>(200, "Success", productService.getHotProducts());
    }
}
//Để Spring Boot tự động chuyển đổi danh sách Product thành JSON:
//Trả về trực tiếp danh sách List<Product> thay vì String.
//Đặt @RequestMapping ở lớp controller để quản lý URL chuẩn tắc.
//Đặt endpoint rõ ràng cho phương thức @GetMapping.