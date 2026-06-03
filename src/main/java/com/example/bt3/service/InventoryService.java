package com.example.bt3.service;

import com.example.bt3.dto.InventoryRequest;
import com.example.bt3.entity.Product;
import com.example.bt3.repository.ProductRepository;
import com.example.bt3.repository.WarehouseKeeperRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class InventoryService {

    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository warehouseKeeperRepository;

    /**
     * Nhập kho: Tăng số lượng sản phẩm dựa trên mã SKU
     */
    @Transactional
    public Product importProduct(InventoryRequest request) {
        log.info("Nhập kho: sku={}, quantity={}, keeperId={}", request.getSku(), request.getQuantity(), request.getKeeperId());

        // Kiểm tra nhân viên kho
        var keeper = warehouseKeeperRepository.findById(request.getKeeperId()).orElse(null);
        if (keeper == null) {
            log.warn("Không tìm thấy nhân viên kho với keeperId={}", request.getKeeperId());
            throw new IllegalArgumentException("Không tìm thấy nhân viên kho với keeperId=" + request.getKeeperId());
        }

        // Kiểm tra sản phẩm
        Product product = productRepository.findBySku(request.getSku()).orElse(null);
        if (product == null) {
            log.warn("Không tìm thấy sản phẩm với sku={}", request.getSku());
            throw new IllegalArgumentException("Không tìm thấy sản phẩm với sku=" + request.getSku());
        }

        // Tăng số lượng
        product.setQuantity(product.getQuantity() + request.getQuantity());
        Product saved = productRepository.save(product);
        log.info("Nhập kho thành công: sku={}, số lượng mới={}, nhân viên={}",
                saved.getSku(), saved.getQuantity(), keeper.getFullName());
        return saved;
    }

    /**
     * Xuất kho: Giảm số lượng sản phẩm dựa trên mã SKU
     * Sử dụng @Modifying + @Query để update trực tiếp xuống DB
     */
    @Transactional
    public Product exportProduct(InventoryRequest request) {
        log.info("Xuất kho: sku={}, quantity={}, keeperId={}", request.getSku(), request.getQuantity(), request.getKeeperId());

        // Kiểm tra nhân viên kho
        var keeper = warehouseKeeperRepository.findById(request.getKeeperId()).orElse(null);
        if (keeper == null) {
            log.warn("Không tìm thấy nhân viên kho với keeperId={}", request.getKeeperId());
            throw new IllegalArgumentException("Không tìm thấy nhân viên kho với keeperId=" + request.getKeeperId());
        }

        // Kiểm tra sản phẩm tồn tại
        Product product = productRepository.findBySku(request.getSku()).orElse(null);
        if (product == null) {
            log.warn("Không tìm thấy sản phẩm với sku={}", request.getSku());
            throw new IllegalArgumentException("Không tìm thấy sản phẩm với sku=" + request.getSku());
        }

        // Kiểm tra tồn kho đủ để xuất
        if (product.getQuantity() < request.getQuantity()) {
            log.warn("Số lượng xuất hàng vượt quá tồn kho: yêu cầu={}, tồn kho={}", request.getQuantity(), product.getQuantity());
            throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
        }

        // Sử dụng @Modifying @Query để update trực tiếp xuống DB
        int updatedRows = productRepository.decreaseQuantityBySku(request.getSku(), request.getQuantity());
        if (updatedRows == 0) {
            log.warn("Không thể xuất kho cho sku={}, có thể do xung đột dữ liệu", request.getSku());
            throw new IllegalArgumentException("Không thể xuất kho, xung đột dữ liệu");
        }

        // Lấy lại sản phẩm sau khi update
        Product updated = productRepository.findBySku(request.getSku()).orElseThrow();
        log.info("Xuất kho thành công: sku={}, số lượng còn lại={}, nhân viên={}",
                updated.getSku(), updated.getQuantity(), keeper.getFullName());
        return updated;
    }

    /**
     * Kiểm kê kho: Lọc sản phẩm có quantity < 5
     */
    public List<Product> getLowStockProducts() {
        log.info("Kiểm kê kho: Lọc sản phẩm có số lượng < 5");
        List<Product> lowStock = productRepository.findByQuantityLessThan(5L);
        log.info("Tìm thấy {} sản phẩm có tồn kho nguy hiểm (< 5)", lowStock.size());
        return lowStock;
    }
}
