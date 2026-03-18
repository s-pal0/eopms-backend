package com.example.eopms.service;

import com.example.eopms.dto.request.OrderRequest;
import com.example.eopms.dto.response.OrderResponse;
import com.example.eopms.security.CustomUserDetails;

import java.util.List;

public interface OrderService {
    OrderResponse createOrder(CustomUserDetails userDetails, OrderRequest orderRequest);
//    List<OrderResponse> getOrderByUser(CustomUserDetails userDetails);
    List<OrderResponse> getOrders(CustomUserDetails userDetails);
    OrderResponse getOrder(Long orderId);
    OrderResponse cancelOrder(CustomUserDetails userDetails, Long orderId);
    OrderResponse shipOrder(CustomUserDetails userDetails, Long orderId);

}
