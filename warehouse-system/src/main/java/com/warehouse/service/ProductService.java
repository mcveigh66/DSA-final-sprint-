package com.warehouse.service;

import com.warehouse.ds.ProductSorter;
import com.warehouse.entity.Product;
import com.warehouse.repository.ProductRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductSorter sorter = new ProductSorter();

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product createProduct(Product product) {
        if (product.getPrice() < 0 || product.getStock() < 0) {
            throw new IllegalArgumentException("Price and stock cannot be negative");
        }
        return productRepository.save(product);
    }

    public List<Product> getSortedProducts(String by) {
        List<Product> products = productRepository.findAll();

        if ("price".equalsIgnoreCase(by)) {
            return sorter.sortByPrice(products);
        } else if ("stock".equalsIgnoreCase(by)) {
            return sorter.sortByStock(products);
        } else {
            throw new IllegalArgumentException("Sort 'by' must be 'price' or 'stock'");
        }
    }
}