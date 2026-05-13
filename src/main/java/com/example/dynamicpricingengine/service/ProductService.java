package com.example.dynamicpricingengine.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dynamicpricingengine.entity.Product;

@Service
public class ProductService {

    private List<Product> products = new ArrayList<>();

    // GET ALL PRODUCTS
    public List<Product> getAllProducts() {
        return products;
    }

    // SAVE PRODUCT
    public Product saveProduct(Product product) {

        // Dynamic Pricing Logic
        if (product.getCategory().equalsIgnoreCase("Electronics")) {
            product.setBasePrice(product.getBasePrice() + 1000);
        }

        products.add(product);

        return product;
    }

    // GET PRODUCT BY ID
    public Product getProductById(Long id) {

        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product Not Found"));
    }

    // UPDATE PRODUCT
    public Product updateProduct(Long id, Product updatedProduct) {

        Product existingProduct = getProductById(id);

        existingProduct.setName(updatedProduct.getName());
        existingProduct.setCategory(updatedProduct.getCategory());
        existingProduct.setBasePrice(updatedProduct.getBasePrice());

        return existingProduct;
    }

    // DELETE PRODUCT
    public String deleteProduct(Long id) {

        Product existingProduct = getProductById(id);

        products.remove(existingProduct);

        return "Product Deleted Successfully";
    }
}