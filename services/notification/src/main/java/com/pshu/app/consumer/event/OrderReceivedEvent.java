package com.pshu.app.consumer.event;

import com.pshu.app.consumer.model.BasketItem;
import com.pshu.app.consumer.model.PaymentMethod;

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