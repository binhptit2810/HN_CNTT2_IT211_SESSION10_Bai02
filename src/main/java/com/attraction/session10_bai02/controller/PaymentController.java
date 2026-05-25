package com.attraction.session10_bai02.controller;

import com.attraction.session10_bai02.dto.PaymentRequest;
import com.attraction.session10_bai02.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public String pay(
            @RequestBody PaymentRequest request
    ) {

        paymentService.pay(request);

        return "Thanh toan thanh cong";
    }

}