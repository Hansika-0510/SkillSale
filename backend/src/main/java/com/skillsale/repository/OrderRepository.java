package com.skillsale.repository;

import com.skillsale.entity.Order;
import com.skillsale.entity.User;
import com.skillsale.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
    List<Order> findByUserId(Long userId);
    List<Order> findByArtisanId(Long artisanId);
    List<Order> findByOrderStatus(OrderStatus status);
}
