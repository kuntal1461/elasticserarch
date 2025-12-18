package com.example.elasticsearch.elasticserarch.repoEalsticsearch;

import java.util.List;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import com.example.elasticsearch.elasticserarch.entityEalsticsearch.orderSerachDocument;


@Repository
public interface OrderSearchRepository extends ElasticsearchRepository<orderSerachDocument, Long>{
    
    List<orderSerachDocument> findByCustomerName(String customerName);
   
}
