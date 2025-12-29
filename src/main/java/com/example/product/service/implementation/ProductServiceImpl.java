package com.example.product.service.implementation;

import com.example.product.entity.Product;
import com.example.product.repository.ProductRepository;
import com.example.product.service.interfaces.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository ProductRepository;

    public List<Product> getAllProducts() {
        return ProductRepository.findAll();
    }

    public Product saveProduct(Product Product) {
        return ProductRepository.save(Product);
    }

    public Product getProductById(Long id) {
        return ProductRepository.findById(id).orElse(null);
    }

    public void deleteProduct(Long id) {
        ProductRepository.deleteById(id);
    }

    public List<Product> searchProducts(String keyword) {
        return ProductRepository.findByNameContainingIgnoreCase(keyword);
    }
}
