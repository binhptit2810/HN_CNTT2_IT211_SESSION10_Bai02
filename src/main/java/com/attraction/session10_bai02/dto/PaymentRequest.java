package com.attraction.session10_bai02.dto;

import lombok.Data;

@Data
public class PaymentRequest {

    private Long orderId;

    private Long userId;

    private Double amount;
}