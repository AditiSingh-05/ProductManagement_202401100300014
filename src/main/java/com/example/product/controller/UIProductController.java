package com.example.product.controller;


import com.example.product.entity.Product;
import com.example.product.service.implementation.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class UIProductController {
    
    @Autowired
    private ProductServiceImpl ProductService;

    @GetMapping
    public String listProducts(Model model) {
        model.addAttribute("products", ProductService.getAllProducts());
        model.addAttribute("product", new Product());
        return "index";
    }

    @GetMapping({"/search", "/search/"})
    public String searchProducts(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        if (keyword == null) {
            model.addAttribute("products", ProductService.getAllProducts());
        } else {
            model.addAttribute("products", ProductService.searchProducts(keyword));
        }
        model.addAttribute("product", new Product());
        return "index";
    }

    @PostMapping("/add")
    public String addProduct(@ModelAttribute Product product) {
        ProductService.saveProduct(product);
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String editProduct(@PathVariable Long id, Model model) {
        Product product = ProductService.getProductById(id);
        model.addAttribute("product", product);
        return "edit";
    }

    @PostMapping("/update")
    public String updateProduct(@ModelAttribute Product product) {
        ProductService.saveProduct(product);
        return "redirect:/products";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        ProductService.deleteProduct(id);
        return "redirect:/products";
    }
}
