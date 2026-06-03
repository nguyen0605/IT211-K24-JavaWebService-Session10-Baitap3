package com.example.bt3.controller;

import com.example.bt3.dto.KeeperRequest;
import com.example.bt3.entity.WarehouseKeeper;
import com.example.bt3.repository.WarehouseKeeperRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/keepers")
@Slf4j
@RequiredArgsConstructor
public class KeeperController {

    private final WarehouseKeeperRepository warehouseKeeperRepository;

    /**
     * POST /api/keepers - Khởi tạo nhân viên kho mới
     */
    @PostMapping
    public ResponseEntity<WarehouseKeeper> createKeeper(@Valid @RequestBody KeeperRequest request) {
        log.info("Request POST /api/keepers: fullName={}, staffCode={}", request.getFullName(), request.getStaffCode());

        WarehouseKeeper keeper = WarehouseKeeper.builder()
                .fullName(request.getFullName())
                .staffCode(request.getStaffCode())
                .build();
        WarehouseKeeper saved = warehouseKeeperRepository.save(keeper);
        log.info("Tạo nhân viên kho thành công: id={}, staffCode={}", saved.getId(), saved.getStaffCode());
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
