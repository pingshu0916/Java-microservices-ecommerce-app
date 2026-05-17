package com.pshu.app.consumer.event;

import com.pshu.app.consumer.model.PaymentMethod;

import java.math.BigDecimal;

public record PaymentReceivedEvent(
        String customerName,
        String email,
        BigDecimal totalPrice,
        PaymentMethod paymentMethod
) {
}
