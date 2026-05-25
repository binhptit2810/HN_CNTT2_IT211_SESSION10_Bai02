package com.attraction.session10_bai02.repository;

import com.attraction.session10_bai02.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository
        extends JpaRepository<Order, Long> {
}