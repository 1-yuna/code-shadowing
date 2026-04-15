package com.sparta.codeshadowing.order.dto;

import com.sparta.codeshadowing.order.entity.Order;
import com.sparta.codeshadowing.product.dto.ProductResponse;
import lombok.Getter;

@Getter
public class OrderResponse {

    private final Long orderId;
    private final ProductResponse product;

    public OrderResponse(Order order) {
        this.orderId = order.getId();
        this.product = new ProductResponse(order.getProduct());
    }

}
