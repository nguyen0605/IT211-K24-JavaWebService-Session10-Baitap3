package com.example.bt3.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class KeeperRequest {

    @NotNull(message = "fullName không được để trống")
    @NotBlank(message = "fullName không được là chuỗi rỗng")
    private String fullName;

    @NotNull(message = "staffCode không được để trống")
    @NotBlank(message = "staffCode không được là chuỗi rỗng")
    private String staffCode;
}
