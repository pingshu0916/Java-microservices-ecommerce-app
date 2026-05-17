package com.pshu.app.orderline.application.mapper;

import com.pshu.app.order.domain.model.Order;
import com.pshu.app.orderline.domain.model.Orderline;
import com.pshu.app.orderline.api.dto.OrderlineRequest;
import com.pshu.app.orderline.api.dto.OrderlineResponse;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class OrderlineMapper {

    public Orderline toOrderLine(OrderlineRequest orderlineRequest) {
        return Orderline.builder()
                .id(orderlineRequest.id())
                .order(
                        Order.builder()
                                .id(orderlineRequest.orderId())
                                .build()
                )
                .productId(orderlineRequest.productId())
                .quantity(orderlineRequest.quantity())
                .build();
    }

    public OrderlineResponse toOrderLineResponse(Orderline orderline) {
        return new OrderlineResponse(orderline.getId(), orderline.getQuantity());
    }
}