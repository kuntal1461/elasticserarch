package com.example.elasticsearch.elasticserarch.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.elasticsearch.elasticserarch.entity.orderEntity;

@Repository
public interface orderrepo  extends JpaRepository<orderEntity, Long>{
    

}
