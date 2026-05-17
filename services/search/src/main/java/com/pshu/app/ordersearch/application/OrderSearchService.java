package com.pshu.app.ordersearch.application;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import com.pshu.app.consumer.event.OrderCreatedEvent;
import com.pshu.app.ordersearch.domain.document.OrderDocument;
import com.pshu.app.ordersearch.application.mapper.OrderMapper;
import com.pshu.app.ordersearch.domain.repository.OrderSearchRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderSearchService {

    private final OrderSearchRepository repository;
    private final OrderMapper mapper;

    public void indexOrder(OrderCreatedEvent event) {
        try {
            log.info("Indexing order with reference: {}", event.reference());

            OrderDocument document = mapper.toDocument(event);
            repository.save(document);

            log.info("Indexed order document with ID: {}", document.getOrderId());
        } catch (Exception e) {
            log.error("Failed to index order document for reference: {}", event.reference(), e);

            throw new RuntimeException("Error indexing order: ", e);
        }
    }
}