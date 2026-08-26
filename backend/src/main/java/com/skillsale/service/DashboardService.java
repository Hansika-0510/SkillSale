package com.skillsale.service;

import com.skillsale.dto.dashboard.DashboardDTO;
import com.skillsale.entity.Artisan;
import com.skillsale.entity.Order;
import com.skillsale.entity.Product;
import com.skillsale.exception.ResourceNotFoundException;
import com.skillsale.repository.ArtisanRepository;
import com.skillsale.repository.OrderRepository;
import com.skillsale.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    private final ArtisanRepository artisanRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public DashboardService(ArtisanRepository artisanRepository,
                           ProductRepository productRepository,
                           OrderRepository orderRepository) {
        this.artisanRepository = artisanRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    public DashboardDTO getDashboard(Long artisanId) {
        Artisan artisan = artisanRepository.findById(artisanId)
                .orElseThrow(() -> new ResourceNotFoundException("Artisan not found with id: " + artisanId));

        List<Product> products = productRepository.findAll().stream()
                .filter(product -> product.getArtisan() != null && product.getArtisan().getId().equals(artisanId))
                .toList();

        List<Order> orders = orderRepository.findByArtisanId(artisanId);

        BigDecimal totalRevenue = orders.stream()
                .map(Order::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Long> orderStatusSummary = new HashMap<>();
        for (var status : orders.stream().map(Order::getOrderStatus).distinct().toList()) {
            orderStatusSummary.put(status.name(), orders.stream().filter(order -> order.getOrderStatus() == status).count());
        }

        long totalCustomers = orders.stream()
                .map(order -> order.getUser() != null ? order.getUser().getId() : null)
                .filter(java.util.Objects::nonNull)
                .distinct()
                .count();

        return new DashboardDTO(
                artisan.getId(),
                (long) orders.size(),
                (long) products.size(),
                totalCustomers,
                totalRevenue,
                BigDecimal.ZERO,
                orderStatusSummary
        );
    }
}
