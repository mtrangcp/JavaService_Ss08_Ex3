package com.btvn.ss8ex3.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class DomesticPaymentRequest {
    @NotNull(message = "Số tiền không được để trống")
    @Positive(message = "Số tiền phải lớn hơn 0")
    private Double amount;

    @NotNull(message = "Loại tiền tệ không được để trống")
    private String currency;
}