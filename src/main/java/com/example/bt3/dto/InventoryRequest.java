package com.example.bt3.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InventoryRequest {

    @NotNull(message = "sku không được để trống")
    @NotBlank(message = "sku không được là chuỗi rỗng")
    private String sku;

    @NotNull(message = "quantity không được để trống")
    @Min(value = 1, message = "quantity phải lớn hơn 0")
    private Long quantity;

    @NotNull(message = "keeperId không được để trống")
    private Long keeperId;
}
