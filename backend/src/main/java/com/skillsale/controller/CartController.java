package com.skillsale.controller;

import com.skillsale.dto.cart.CartDTO;
import com.skillsale.dto.cart.CartItemDTO;
import com.skillsale.service.CartService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/users/{userId}/cart")
    public ResponseEntity<CartDTO> getCart(@PathVariable Long userId) {
        return ResponseEntity.ok(cartService.getCart(userId));
    }

    @PostMapping("/users/{userId}/cart/items")
    public ResponseEntity<CartDTO> addItem(@PathVariable Long userId,
                                          @Valid @RequestBody CartItemDTO itemDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cartService.addItem(userId, itemDTO));
    }

    @PutMapping("/users/{userId}/cart/items/{productId}")
    public ResponseEntity<CartDTO> updateQuantity(@PathVariable Long userId,
                                                @PathVariable Long productId,
                                                @RequestParam Integer quantity) {
        return ResponseEntity.ok(cartService.updateQuantity(userId, productId, quantity));
    }

    @DeleteMapping("/users/{userId}/cart/items/{productId}")
    public ResponseEntity<CartDTO> removeItem(@PathVariable Long userId, @PathVariable Long productId) {
        return ResponseEntity.ok(cartService.removeItem(userId, productId));
    }

    @DeleteMapping("/users/{userId}/cart")
    public ResponseEntity<Void> clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
}
