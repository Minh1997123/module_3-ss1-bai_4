package com.example.ss1_bai2;

import org.springframework.beans.factory.annotation.Autowired;

public class ProductController {
    public  ProductService productService ;


    @Autowired
    public ProductController(ProductService newproductService){
        this.productService = newproductService;
    }
}
