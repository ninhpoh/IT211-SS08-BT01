package com.medisoft.bt01.controller;

import com.medisoft.bt01.model.dto.StockRequest;
import com.medisoft.bt01.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/stock-in")
    public String stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ) {
        productService.stockIn(
                request.getSku(),
                request.getQuantity(),
                username,
                role
        );

        return "Stock in success";
    }

    @PostMapping("/stock-out")
    public String stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ) {
        productService.stockOut(
                request.getSku(),
                request.getQuantity(),
                username,
                role
        );

        return "Stock out success";
    }

    @DeleteMapping("/{id}")
    public String delete(
            @PathVariable Long id,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {
        productService.deleteProduct(id, username, role);

        return "Deleted";
    }

    @GetMapping("/inspect")
    public String inspect(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {
        return productService.inspectInventory(username, role);
    }
}