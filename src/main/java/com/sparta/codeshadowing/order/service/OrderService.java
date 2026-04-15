package com.sparta.codeshadowing.order.service;

import com.sparta.codeshadowing.order.dto.OrderRequest;
import com.sparta.codeshadowing.order.dto.OrderResponse;
import com.sparta.codeshadowing.order.entity.Order;
import com.sparta.codeshadowing.order.repository.OrderRepository;
import com.sparta.codeshadowing.product.entity.Product;
import com.sparta.codeshadowing.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Transactional
    public OrderResponse createOrder(OrderRequest request) {
        Product product = findProductById(request.getProductId());

        Order order = new Order(product);
        Order saved = orderRepository.save(order);
        OrderResponse response = new OrderResponse(saved);
        return response;
    }

    public OrderResponse getOrder(Long id) {
        Order order = findOrderById(id);
        return new OrderResponse(order);
    }

    private Product findProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "해당 상품이 존재하지 않습니다. id=" + id));

    }

    private Order findOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "해당 주문이 존재하지 않습니다. id=" + id));
    }

}
