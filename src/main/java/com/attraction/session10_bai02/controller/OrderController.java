package com.attraction.session10_bai02.controller;

import com.attraction.session10_bai02.dto.OrderRequest;
import com.attraction.session10_bai02.model.Order;
import com.attraction.session10_bai02.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public Order createOrder(
            @RequestBody OrderRequest request
    ) {

        return orderService.createOrder(request);
    }

}