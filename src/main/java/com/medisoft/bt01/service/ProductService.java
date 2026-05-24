package com.medisoft.bt01.service;

import com.medisoft.bt01.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public void stockIn(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {
        int updated = productRepository.stockIn(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException("Product not found");
        }
    }

    public void stockOut(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {
        int updated = productRepository.stockOut(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException("Insufficient stock");
        }
    }

    public void deleteProduct(
            Long id,
            String username,
            String role
    ) {
        productRepository.deleteById(id);
    }

    public String inspectInventory(
            String username,
            String role
    ) {

        try {
            Thread.sleep(300);
        } catch (Exception e) {
        }

        return "Inventory inspected";
    }
}
