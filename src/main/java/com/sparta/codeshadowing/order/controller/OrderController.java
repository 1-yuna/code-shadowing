package com.sparta.codeshadowing.order.controller;

import com.sparta.codeshadowing.order.dto.OrderRequest;
import com.sparta.codeshadowing.order.dto.OrderResponse;
import com.sparta.codeshadowing.order.entity.Order;
import com.sparta.codeshadowing.order.repository.OrderRepository;
import com.sparta.codeshadowing.order.service.OrderService;
import com.sparta.codeshadowing.product.entity.Product;
import com.sparta.codeshadowing.product.repository.ProductRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    @Transactional
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody OrderRequest request) {
        OrderResponse response = orderService.createOrder(request);
        return ResponseEntity.created(URI.create("/api/orders/" + response.getOrderId())).body(response);
    }

    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    public ResponseEntity<OrderResponse> getOrder(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrder(id));
    }
}

