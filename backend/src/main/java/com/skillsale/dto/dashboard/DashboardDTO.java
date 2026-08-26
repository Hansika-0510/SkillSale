package com.skillsale.dto.dashboard;

import java.math.BigDecimal;
import java.util.Map;

public class DashboardDTO {

    private Long artisanId;
    private Long totalOrders;
    private Long totalProducts;
    private Long totalCustomers;
    private BigDecimal totalRevenue;
    private BigDecimal pendingPayout;
    private Map<String, Long> orderStatusSummary;

    public DashboardDTO() {
    }

    public DashboardDTO(Long artisanId, Long totalOrders, Long totalProducts, Long totalCustomers,
                        BigDecimal totalRevenue, BigDecimal pendingPayout, Map<String, Long> orderStatusSummary) {
        this.artisanId = artisanId;
        this.totalOrders = totalOrders;
        this.totalProducts = totalProducts;
        this.totalCustomers = totalCustomers;
        this.totalRevenue = totalRevenue;
        this.pendingPayout = pendingPayout;
        this.orderStatusSummary = orderStatusSummary;
    }

    public Long getArtisanId() {
        return artisanId;
    }

    public void setArtisanId(Long artisanId) {
        this.artisanId = artisanId;
    }

    public Long getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(Long totalOrders) {
        this.totalOrders = totalOrders;
    }

    public Long getTotalProducts() {
        return totalProducts;
    }

    public void setTotalProducts(Long totalProducts) {
        this.totalProducts = totalProducts;
    }

    public Long getTotalCustomers() {
        return totalCustomers;
    }

    public void setTotalCustomers(Long totalCustomers) {
        this.totalCustomers = totalCustomers;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public BigDecimal getPendingPayout() {
        return pendingPayout;
    }

    public void setPendingPayout(BigDecimal pendingPayout) {
        this.pendingPayout = pendingPayout;
    }

    public Map<String, Long> getOrderStatusSummary() {
        return orderStatusSummary;
    }

    public void setOrderStatusSummary(Map<String, Long> orderStatusSummary) {
        this.orderStatusSummary = orderStatusSummary;
    }
}
