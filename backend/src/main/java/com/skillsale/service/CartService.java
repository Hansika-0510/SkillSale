package com.skillsale.service;

import com.skillsale.dto.cart.CartDTO;
import com.skillsale.dto.cart.CartItemDTO;
import com.skillsale.entity.Cart;
import com.skillsale.entity.CartItem;
import com.skillsale.entity.Product;
import com.skillsale.entity.User;
import com.skillsale.exception.InvalidDataException;
import com.skillsale.exception.ResourceNotFoundException;
import com.skillsale.repository.CartItemRepository;
import com.skillsale.repository.CartRepository;
import com.skillsale.repository.ProductRepository;
import com.skillsale.repository.UserRepository;
import jakarta.validation.Validator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final Validator validator;

    public CartService(CartRepository cartRepository,
                       CartItemRepository cartItemRepository,
                       ProductRepository productRepository,
                       UserRepository userRepository,
                       Validator validator) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.validator = validator;
    }

    public CartDTO getCart(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        Cart cart = cartRepository.findByUser(user)
                .orElseGet(() -> cartRepository.save(new Cart(user)));

        return mapToDTO(cart);
    }

    @Transactional
    public CartDTO addItem(Long userId, CartItemDTO itemDTO) {
        if (itemDTO == null) {
            throw new InvalidDataException("Cart item cannot be null.");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        Cart cart = cartRepository.findByUser(user)
                .orElseGet(() -> cartRepository.save(new Cart(user)));

        Product product = productRepository.findById(itemDTO.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with id: " + itemDTO.getProductId()));

        if (itemDTO.getQuantity() == null || itemDTO.getQuantity() < 1) {
            throw new InvalidDataException("Quantity must be at least 1.");
        }

        CartItem existing = cartItemRepository
                .findByCartAndProduct(cart, product)
                .orElse(null);

        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + itemDTO.getQuantity());
            cartItemRepository.save(existing);
        } else {
            CartItem newItem = new CartItem(
                    cart,
                    product,
                    itemDTO.getQuantity(),
                    product.getPrice()
            );

            cartItemRepository.save(newItem);
        }

        return mapToDTO(cartRepository.save(cart));
    }

    @Transactional
    public CartDTO updateQuantity(Long userId, Long productId, Integer quantity) {

        if (quantity == null || quantity < 0) {
            throw new InvalidDataException("Quantity must be zero or more.");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + userId));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cart not found for user id: " + userId));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with id: " + productId));

        CartItem item = cartItemRepository.findByCartAndProduct(cart, product)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cart item not found for product id: " + productId));

        if (quantity == 0) {
            cartItemRepository.delete(item);
            cart.getItems().remove(item);
        } else {
            item.setQuantity(quantity);
            cartItemRepository.save(item);
        }

        return mapToDTO(cart);
    }

    @Transactional
    public CartDTO removeItem(Long userId, Long productId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + userId));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cart not found for user id: " + userId));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with id: " + productId));

        CartItem item = cartItemRepository.findByCartAndProduct(cart, product)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cart item not found for product id: " + productId));

        cartItemRepository.delete(item);

        cart.getItems().remove(item);

        return mapToDTO(cart);
    }

    @Transactional
    public void clearCart(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + userId));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cart not found for user id: " + userId));

        cartItemRepository.deleteByCart(cart);
        cart.getItems().clear();
    }

    private CartDTO mapToDTO(Cart cart) {

        List<CartItemDTO> items = new ArrayList<>();
        double total = 0.0;

        for (CartItem item : cart.getItems()) {

            Product product = item.getProduct();

            double lineTotal = item.getUnitPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()))
                    .doubleValue();

            total += lineTotal;

            items.add(new CartItemDTO(
                    item.getId(),
                    product.getId(),
                    product.getName(),
                    product.getImageUrl(),
                    item.getUnitPrice().doubleValue(),
                    item.getQuantity()
            ));
        }

        return new CartDTO(
                cart.getId(),
                cart.getUser() != null ? cart.getUser().getId() : null,
                items,
                total
        );
    }
}