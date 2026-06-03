package com.example.bt3.controller;

import com.example.bt3.dto.InventoryRequest;
import com.example.bt3.entity.Product;
import com.example.bt3.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inventory")
@Slf4j
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    /**
     * POST /api/inventory/import - Nhập kho
     */
    @PostMapping("/import")
    public ResponseEntity<?> importProduct(@Valid @RequestBody InventoryRequest request) {
        log.info("Request POST /api/inventory/import: sku={}, quantity={}, keeperId={}",
                request.getSku(), request.getQuantity(), request.getKeeperId());
        try {
            Product product = inventoryService.importProduct(request);
            return ResponseEntity.ok(product);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * POST /api/inventory/export - Xuất kho
     */
    @PostMapping("/export")
    public ResponseEntity<?> exportProduct(@Valid @RequestBody InventoryRequest request) {
        log.info("Request POST /api/inventory/export: sku={}, quantity={}, keeperId={}",
                request.getSku(), request.getQuantity(), request.getKeeperId());
        try {
            Product product = inventoryService.exportProduct(request);
            return ResponseEntity.ok(product);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * GET /api/inventory/low-stock - Kiểm kê sản phẩm tồn kho thấp
     */
    @GetMapping("/low-stock")
    public ResponseEntity<List<Product>> getLowStock() {
        log.info("Request GET /api/inventory/low-stock");
        return ResponseEntity.ok(inventoryService.getLowStockProducts());
    }
}
