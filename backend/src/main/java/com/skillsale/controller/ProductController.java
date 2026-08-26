package com.skillsale.controller;

import com.skillsale.dto.product.ProductDTO;
import com.skillsale.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public ResponseEntity<List<ProductDTO>> getAllPublishedProducts() {
        return ResponseEntity.ok(productService.getAllPublishedProducts());
    }

    @GetMapping("/artisans/{artisanId}/products")
    public ResponseEntity<List<ProductDTO>> getProductsByArtisan(@PathVariable Long artisanId) {
        return ResponseEntity.ok(productService.getProductsByArtisan(artisanId));
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @PostMapping("/artisans/{artisanId}/categories/{categoryId}/products")
    public ResponseEntity<ProductDTO> createProduct(@PathVariable Long artisanId,
                                                  @PathVariable Long categoryId,
                                                  @Valid @RequestBody ProductDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productService.createProduct(artisanId, categoryId, request));
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<ProductDTO> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductDTO request) {
        return ResponseEntity.ok(productService.updateProduct(id, request));
    }

    @PatchMapping("/products/{id}/publish")
    public ResponseEntity<ProductDTO> publishProduct(@PathVariable Long id, @RequestParam boolean publish) {
        return ResponseEntity.ok(productService.publishProduct(id, publish));
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
