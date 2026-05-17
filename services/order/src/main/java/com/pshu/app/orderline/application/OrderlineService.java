package com.pshu.app.orderline.application;

import com.pshu.app.orderline.application.mapper.OrderlineMapper;
import com.pshu.app.orderline.domain.repository.OrderlineRepository;
import com.pshu.app.orderline.api.dto.OrderlineRequest;
import com.pshu.app.orderline.api.dto.OrderlineResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderlineService {

    private final OrderlineRepository orderlineRepository;
    private final OrderlineMapper orderlineMapper;

    public Integer saveOrderLine(OrderlineRequest orderlineRequest) {
        var order = orderlineMapper.toOrderLine(orderlineRequest);
        return orderlineRepository.save(order).getId();
    }

    public List<OrderlineResponse> getOrderLinesByOrderId(Integer orderId) {
        return orderlineRepository.findAllByOrderId(orderId)
                .stream()
                .map(orderlineMapper::toOrderLineResponse)
                .collect(Collectors.toList());
    }
}