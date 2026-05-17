package com.pshu.app.basket.application.mapper;

import com.pshu.app.basket.api.dto.BasketResponse;
import com.pshu.app.basket.domain.model.Basket;
import com.pshu.app.basket.domain.model.BasketItem;
import com.pshu.app.basket.domain.model.ItemType;
import com.pshu.app.basket.infrastructure.client.product.ProductResponse;
import org.springframework.stereotype.Component;

@Component
public class BasketMapper {

    public BasketResponse toBasketResponse(Basket basket) {
        if (basket == null) return null;
        return new BasketResponse(basket.getCustomerId(), basket.getItems());
    }

    public BasketItem toBasketItem(ProductResponse productResponse, Integer quantity) {
        return new BasketItem(
                productResponse.productId(),
                productResponse.productName(),
                productResponse.basePrice(),
                productResponse.manufacturer(),
                productResponse.categoryId(),
                ItemType.PHYSICAL,
                quantity
        );
    }
}
