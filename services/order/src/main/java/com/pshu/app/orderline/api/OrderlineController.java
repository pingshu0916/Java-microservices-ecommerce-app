package com.pshu.app.orderline.api;

import com.pshu.app.orderline.application.OrderlineService;
import com.pshu.app.orderline.api.dto.OrderlineResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/order-lines")
public class OrderlineController {

    private final OrderlineService orderlineService;

    @GetMapping("/order/{order-id}")
    public ResponseEntity<List<OrderlineResponse>> getOrderLinesByOrderId(
            @PathVariable("order-id") Integer orderId
    ) {
        return ResponseEntity.ok(orderlineService.getOrderLinesByOrderId(orderId));
    }
}