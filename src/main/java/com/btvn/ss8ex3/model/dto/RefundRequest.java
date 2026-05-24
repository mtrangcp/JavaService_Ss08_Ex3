package com.btvn.ss8ex3.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class RefundRequest {

    @NotBlank(message = "Mã giao dịch không được để trống")
    @Pattern(
            regexp = "^[a-zA-Z0-9]{3,20}$",
            message = "Mã giao dịch không hợp lệ!"
    )
    private String transactionCode;

    @NotNull(message = "Số tiền hoàn không được để trống")
    @Positive(message = "Số tiền hoàn phải lớn hơn 0")
    private Double amount;
}