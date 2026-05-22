package com.example.bai2.controller;

import com.example.bai2.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class ProductController {
    private ProductService productService;

    @GetMapping
    public String addProduct() {
        productService.add();
        return "add Product";
    }
}
