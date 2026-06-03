package com.example.bt3.repository;

import com.example.bt3.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    /**
     * Tìm các sản phẩm có quantity < threshold (low-stock)
     */
    List<Product> findByQuantityLessThan(Long threshold);

    /**
     * Xuất kho: Update trực tiếp xuống DB bằng @Modifying + @Query
     * Nghiêm cấm kéo Object lên JVM rồi setQuantity()
     */
    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity - :quantity WHERE p.sku = :sku AND p.quantity >= :quantity")
    int decreaseQuantityBySku(@Param("sku") String sku, @Param("quantity") Long quantity);
}
