package com.attraction.session10_bai02.service;

import com.attraction.session10_bai02.dto.OrderRequest;
import com.attraction.session10_bai02.model.Order;
import com.attraction.session10_bai02.model.User;
import com.attraction.session10_bai02.repository.OrderRepository;
import com.attraction.session10_bai02.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Order createOrder(OrderRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new RuntimeException("Khong tim thay user"));

        Order order = new Order(
                null,
                user,
                request.getTotalAmount(),
                "PENDING"
        );

        log.info(
                "Tao order thanh cong cho userId={}",
                user.getId()
        );

        return orderRepository.save(order);
    }

}