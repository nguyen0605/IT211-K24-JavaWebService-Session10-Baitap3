package com.example.bt3.controller;

import com.example.bt3.dto.ProductRequest;
import com.example.bt3.entity.Product;
import com.example.bt3.repository.ProductRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@Slf4j
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;

    /**
     * POST /api/products - Khởi tạo hàng hóa mới
     */
    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody ProductRequest request) {
        log.info("Request POST /api/products: name={}, quantity={}, sku={}",
                request.getName(), request.getQuantity(), request.getSku());

        Product product = Product.builder()
                .name(request.getName())
                .quantity(request.getQuantity())
                .sku(request.getSku())
                .build();
        Product saved = productRepository.save(product);
        log.info("Tạo sản phẩm thành công: id={}, sku={}", saved.getId(), saved.getSku());
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
