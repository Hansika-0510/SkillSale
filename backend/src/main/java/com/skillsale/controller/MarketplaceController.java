package com.skillsale.controller;

import com.skillsale.dto.product.ProductDTO;
import com.skillsale.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MarketplaceController {

    private final ProductService productService;

    public MarketplaceController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/marketplace")
    public ResponseEntity<List<ProductDTO>> getMarketplace(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false, defaultValue = "createdAt") String sortBy,
            @RequestParam(required = false, defaultValue = "desc") String direction) {

        return ResponseEntity.ok(productService.getPublishedMarketplaceProducts(category, minPrice, maxPrice, sortBy, direction));
    }

    @GetMapping("/marketplace/search")
    public ResponseEntity<List<ProductDTO>> searchMarketplace(@RequestParam String keyword) {
        return ResponseEntity.ok(productService.searchPublishedProducts(keyword));
    }
}
