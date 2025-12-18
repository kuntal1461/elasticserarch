package com.example.elasticsearch.elasticserarch.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.elasticsearch.elasticserarch.entityEalsticsearch.orderSerachDocument;

@Service
public interface OrderSearchService {
    
    List<orderSerachDocument> findByCustomerName(String customerName);

}
