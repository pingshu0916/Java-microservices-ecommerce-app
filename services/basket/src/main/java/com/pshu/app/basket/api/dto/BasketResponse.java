package com.pshu.app.basket.api.dto;

import com.pshu.app.basket.domain.model.BasketItem;

import java.util.List;

public record BasketResponse(
        String customerId,
        List<BasketItem> items
) {
}