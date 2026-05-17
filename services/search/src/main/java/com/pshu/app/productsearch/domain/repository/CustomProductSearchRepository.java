package com.pshu.app.productsearch.domain.repository;

import com.pshu.app.productsearch.api.dto.ProductSearchRequest;
import com.pshu.app.productsearch.domain.document.ProductDocument;
import org.springframework.data.elasticsearch.core.SearchHits;

public interface CustomProductSearchRepository {

    SearchHits<ProductDocument> search(ProductSearchRequest productSearchRequest);
}
