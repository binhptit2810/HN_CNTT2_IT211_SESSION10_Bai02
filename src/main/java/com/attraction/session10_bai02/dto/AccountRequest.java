package com.attraction.session10_bai02.dto;

import lombok.Data;

@Data
public class AccountRequest {

    private Long userId;

    private Double balance;
}