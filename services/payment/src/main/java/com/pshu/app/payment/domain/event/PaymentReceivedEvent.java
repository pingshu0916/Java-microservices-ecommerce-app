package com.pshu.app.payment.domain.event;

import com.pshu.app.payment.PaymentMethod;

import java.math.BigDecimal;

public record PaymentReceivedEvent(
        String customerName,
        String email,
        BigDecimal totalPrice,
        PaymentMethod paymentMethod
) {
}