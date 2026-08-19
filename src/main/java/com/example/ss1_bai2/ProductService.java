package com.example.ss1_bai2;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    List<Product> productList = new ArrayList<>();

    public ProductService(List<Product> productList) {
        this.productList = productList;
    }

    public ProductService() {

        productList.add(new Product(1, "Laptop Dell XPS", 1500.0f));
        productList.add(new Product(2, "iPhone 15 Pro", 1200.0f));
        productList.add(new Product(3, "Tai nghe Sony WH-1000XM5", 350.0f));
    }
    public List<Product> getAllProducts() {
        return productList;
    }
}
