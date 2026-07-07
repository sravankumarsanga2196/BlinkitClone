package com.app.controller;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.app.dto.OrderRequest;
import com.app.entity.Order;
import com.app.service.OrderService;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/place")
    public Order placeOrder(
            @RequestBody OrderRequest request
    ) {

        return orderService.placeOrder(request);
    }

    @PutMapping("/cancel/{orderId}")
    public Order cancelOrder(
            @PathVariable Long orderId
    ) {

        return orderService.cancelOrder(orderId);
    }
}