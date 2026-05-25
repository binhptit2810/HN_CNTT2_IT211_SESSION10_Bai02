package com.attraction.session10_bai02.dto;

import lombok.Data;

@Data
public class OrderRequest {

    private Long userId;

    private Double totalAmount;
}