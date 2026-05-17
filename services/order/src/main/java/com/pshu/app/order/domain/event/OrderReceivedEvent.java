package com.pshu.app.order.domain.event;

import com.pshu.app.order.infrastructure.client.basket.BasketItem;
import com.pshu.app.order.infrastructure.client.payment.PaymentMethod;

import java.math.BigDecimal;
import java.util.List;

public record OrderReceivedEvent(
        String customerName,
        String customerEmail,
        String reference,
        PaymentMethod paymentMethod,
        List<BasketItem> productsToPurchase,
        BigDecimal totalPrice
) {
}