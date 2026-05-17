package com.pshu.app.basket.domain.repository;

import com.pshu.app.basket.domain.model.Basket;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BasketRepository extends CrudRepository<Basket, String> {
}