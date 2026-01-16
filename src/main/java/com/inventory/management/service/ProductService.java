package com.inventory.management.service;

import com.inventory.management.model.Product;
import com.inventory.management.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAllProducts() {
        log.debug("Fetching all products");
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        log.debug("Fetching product with id: {}", id);
        return productRepository.findById(id);
    }

    public Optional<Product> getProductBySku(String sku) {
        log.debug("Fetching product with SKU: {}", sku);
        return productRepository.findBySku(sku);
    }

    public Product createProduct(Product product) {
        log.info("Creating new product with SKU: {}", product.getSku());
        if (productRepository.existsBySku(product.getSku())) {
            throw new IllegalArgumentException("Product with SKU " + product.getSku() + " already exists");
        }
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product productDetails) {
        log.info("Updating product with id: {}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + id));

        product.setName(productDetails.getName());
        product.setDescription(productDetails.getDescription());
        product.setUnitPrice(productDetails.getUnitPrice());
        product.setCurrentStock(productDetails.getCurrentStock());
        product.setReorderPoint(productDetails.getReorderPoint());
        product.setSafetyStock(productDetails.getSafetyStock());
        product.setLeadTimeDays(productDetails.getLeadTimeDays());

        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        log.info("Deleting product with id: {}", id);
        if (!productRepository.existsById(id)) {
            throw new IllegalArgumentException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    public List<Product> searchProductsByName(String name) {
        log.debug("Searching products with name containing: {}", name);
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Product> getProductsBelowReorderPoint() {
        log.debug("Fetching products below reorder point");
        return productRepository.findProductsBelowReorderPoint();
    }

    public List<Product> getProductsBelowSafetyStock() {
        log.debug("Fetching products below safety stock");
        return productRepository.findProductsBelowSafetyStock();
    }

    public long countProductsBelowReorderPoint() {
        return productRepository.countProductsBelowReorderPoint();
    }

    public void updateStock(Long productId, int quantityChange) {
        log.info("Updating stock for product id: {} by {}", productId, quantityChange);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + productId));

        int newStock = product.getCurrentStock() + quantityChange;
        if (newStock < 0) {
            throw new IllegalArgumentException("Insufficient stock. Current stock: " + product.getCurrentStock());
        }

        product.setCurrentStock(newStock);
        productRepository.save(product);
    }
}
