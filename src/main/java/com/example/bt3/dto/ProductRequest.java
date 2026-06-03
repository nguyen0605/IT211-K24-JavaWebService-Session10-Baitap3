package com.example.bt3.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {

    @NotNull(message = "name không được để trống")
    @NotBlank(message = "name không được là chuỗi rỗng")
    private String name;

    @NotNull(message = "quantity không được để trống")
    @Min(value = 0, message = "quantity phải >= 0")
    private Long quantity;

    @NotNull(message = "sku không được để trống")
    @NotBlank(message = "sku không được là chuỗi rỗng")
    private String sku;
}
