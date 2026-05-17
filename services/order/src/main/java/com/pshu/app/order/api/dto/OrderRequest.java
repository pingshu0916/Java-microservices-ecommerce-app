package com.pshu.app.order.api.dto;

import com.pshu.app.order.infrastructure.client.payment.PaymentMethod;
import jakarta.validation.constraints.NotBlank;

public record OrderRequest(
        @NotBlank(message = "Order reference number can not be blank")
        String reference,

        PaymentMethod paymentMethod
) {
}
