package com.bt4;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    static class Product {
        private String productId;
        private String name;
        private String description;
        private double price;

        public Product(String productId, String name, String description, double price) {
            this.productId = productId;
            this.name = name;
            this.description = description;
            this.price = price;
        }

        // Getters & setters
        public String getProductId() { return productId; }
        public void setProductId(String productId) { this.productId = productId; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
    }

    private Map<String, Product> productRepo = new HashMap<>();

    // PUT: cập nhật toàn bộ thông tin sản phẩm
    @PutMapping("/{productId}")
    public Object updateProduct(@PathVariable String productId, @RequestBody Product updated) {
        if (!productRepo.containsKey(productId)) {
            return Map.of("error", "Product with ID " + productId + " not found");
        }
        // Ghi đè toàn bộ thông tin
        updated.setProductId(productId);
        productRepo.put(productId, updated);
        return updated;
    }

    // DELETE: xóa sản phẩm theo ID
    @DeleteMapping("/{productId}")
    public Object deleteProduct(@PathVariable String productId) {
        if (!productRepo.containsKey(productId)) {
            return Map.of("error", "Product with ID " + productId + " not found");
        }
        productRepo.remove(productId);
        return Map.of("message", "Product with ID " + productId + " deleted successfully");
    }
}

//Sai HTTP Method Annotation
//
//Dùng @PostMapping để cập nhật là sai.
//
//Theo quy tắc RESTful, PUT mới là phương thức chuẩn để cập nhật toàn bộ tài nguyên.
//
//POST chỉ dùng để tạo mới.
//
//Endpoint không chuẩn RESTful cho update
//
//Khi cập nhật, URL phải chứa định danh tài nguyên (/products/{productId}) và dùng PUT.
//
//Việc dùng POST với {productId} gây nhầm lẫn: trông như tạo mới nhưng lại có ID trong path.
//
//Chuẩn đúng: @PutMapping("/products/{productId}").