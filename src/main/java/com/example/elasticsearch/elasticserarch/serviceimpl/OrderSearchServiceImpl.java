package com.example.elasticsearch.elasticserarch.serviceimpl;

import com.example.elasticsearch.elasticserarch.entityEalsticsearch.orderSerachDocument;
import com.example.elasticsearch.elasticserarch.repoEalsticsearch.OrderSearchRepository;
import com.example.elasticsearch.elasticserarch.service.OrderSearchService;

import lombok.extern.slf4j.Slf4j;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@Transactional
public class OrderSearchServiceImpl implements OrderSearchService{
    

    @Autowired
    private OrderSearchRepository orderSearchRepository;

    
    @Override
    public List<orderSerachDocument> findByCustomerName(String customerName) {

        return orderSearchRepository.findByCustomerName(customerName);
    }
    
}
