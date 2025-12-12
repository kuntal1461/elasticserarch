package com.example.elasticsearch.elasticserarch.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "order")
@Builder(toBuilder = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class orderEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "app_seq_no")
    private String appSeqNoo;

    @Column(name = "order_price")
    private Double orderPrice;

    @Column(name = "customer_name")
    private String customerName;
    
}
