package com.example.product.service.interfaces;

import com.example.product.entity.Product;

import java.util.List;

public interface ProductService {

    List<Product> getAllProducts();

    Product saveProduct(Product product);

    Product getProductById(Long id);

    void deleteProduct(Long id);

    List<Product> searchProducts(String keyword);
}
