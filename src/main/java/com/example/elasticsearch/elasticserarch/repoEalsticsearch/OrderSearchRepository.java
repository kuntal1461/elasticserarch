package com.example.elasticsearch.elasticserarch.repoEalsticsearch;

import java.util.List;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import com.example.elasticsearch.elasticserarch.entityEalsticsearch.orderSerachDocument;


public interface OrderSearchRepository extends ElasticsearchRepository<orderSerachDocument, Long>{
    
    List<orderSerachDocument> findByCustomerName(String customerName);
   
}
