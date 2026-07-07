package com.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.app.dto.OrderRequest;
import com.app.entity.Cart;
import com.app.entity.CartItem;
import com.app.entity.Order;
import com.app.entity.OrderStatus;
import com.app.entity.User;
import com.app.repository.CartRepository;
import com.app.repository.OrderRepository;
import com.app.repository.UserRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final NotificationService notificationService;

    public Order placeOrder(
            OrderRequest request
    ) {

        User user = userRepository.findById(
                request.getUserId()
        ).orElseThrow();

        Cart cart = cartRepository.findById(
                request.getCartId()
        ).orElseThrow();

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem item : cart.getItems()) {

            BigDecimal itemTotal =
                    item.getProduct()
                            .getPrice()
                            .multiply(
                                    BigDecimal.valueOf(
                                            item.getQuantity()
                                    )
                            );

            total = total.add(itemTotal);
        }

        Order order = Order.builder()
                .user(user)
                .totalAmount(total)
                .status(OrderStatus.PLACED)
                .orderTime(LocalDateTime.now())
                .build();

        // SAVE ORDER
        Order savedOrder = orderRepository.save(order);

        // SEND EMAIL NOTIFICATION
        notificationService.sendOrderConfirmation(
                user.getEmail(),
                savedOrder.getId()
        );

        return savedOrder;
    }

    public Order cancelOrder(Long orderId) {

        Order order = orderRepository.findById(
                orderId
        ).orElseThrow();

        order.setStatus(OrderStatus.CANCELLED);

        return orderRepository.save(order);
    }
}