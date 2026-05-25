package com.attraction.session10_bai02.service;

import com.attraction.session10_bai02.dto.PaymentRequest;
import com.attraction.session10_bai02.model.Order;
import com.attraction.session10_bai02.model.UserAccount;
import com.attraction.session10_bai02.repository.OrderRepository;
import com.attraction.session10_bai02.repository.UserAccountRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final OrderRepository orderRepository;
    private final UserAccountRepository accountRepository;

    @Transactional
    public void pay(PaymentRequest request) {

        try {

            Order order = orderRepository.findById(
                    request.getOrderId()
            ).orElse(null);

            if (order == null) {

                log.warn(
                        "Khong tim thay orderId={}",
                        request.getOrderId()
                );

                return;
            }

            if (!order.getUser().getId().equals(request.getUserId())) {

                log.warn(
                        "User {} khong duoc phep thanh toan order {}",
                        request.getUserId(),
                        request.getOrderId()
                );

                return;
            }

            if (order.getStatus().equals("PAID")) {

                log.warn(
                        "Order {} da duoc thanh toan",
                        request.getOrderId()
                );

                return;
            }

            UserAccount account = accountRepository
                    .findByUserId(request.getUserId())
                    .orElse(null);

            if (account == null) {

                log.warn(
                        "Khong tim thay tai khoan cua userId={}",
                        request.getUserId()
                );

                return;
            }

            if (account.getBalance() < request.getAmount()) {

                log.warn(
                        "Tai khoan userId={} khong du tien",
                        request.getUserId()
                );

                return;
            }

            if (request.getAmount() == 9999) {

                throw new RuntimeException("Đứt kết nối DB");
            }

            account.setBalance(
                    account.getBalance() - request.getAmount()
            );

            order.setStatus("PAID");

            accountRepository.save(account);

            orderRepository.save(order);

            log.info(
                    "Thanh toan thanh cong orderId={} boi userId={}",
                    request.getOrderId(),
                    request.getUserId()
            );

        } catch (Exception e) {

            log.error(
                    "Loi he thong khi thanh toan orderId={}",
                    request.getOrderId(),
                    e
            );

            throw e;
        }

    }

}