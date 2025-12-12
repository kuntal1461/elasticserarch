package com.example.elasticsearch.elasticserarch.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class OrderPageController {

    @GetMapping("/")
    public String showOrderSearch() {
        return "order-search";
    }
}
