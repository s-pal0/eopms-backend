package com.example.eopms.repository;

import com.example.eopms.domain.entity.Order;
import com.example.eopms.domain.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    Optional<Order> findByIdAndOrderStatus(Long orderId, OrderStatus orderStatus);
    List<Order> findByUserId(Long userId);
}
