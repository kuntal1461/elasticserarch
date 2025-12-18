package com.example.elasticsearch.elasticserarch.entityEalsticsearch;

import javax.persistence.Id;

import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(indexName = "orders_index")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class orderSerachDocument {

    @Id
    private Long id;

    @Field(type = FieldType.Keyword)
    private String appSeqNo;

    @Field(type = FieldType.Double)
    private Double orderPrice;

    @Field(type = FieldType.Keyword)
    private String customerName;
}
