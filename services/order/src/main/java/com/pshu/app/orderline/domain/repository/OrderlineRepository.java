package com.pshu.app.orderline.domain.repository;

import com.pshu.app.orderline.domain.model.Orderline;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderlineRepository extends JpaRepository<Orderline, Integer> {
    List<Orderline> findAllByOrderId(Integer orderId);
}
