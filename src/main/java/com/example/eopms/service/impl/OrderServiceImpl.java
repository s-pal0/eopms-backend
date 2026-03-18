package com.example.eopms.service.impl;

import com.example.eopms.constant.AppConstants;
import com.example.eopms.constant.MessageConstants;
import com.example.eopms.domain.enums.UserRole;
import com.example.eopms.dto.request.OrderRequest;
import com.example.eopms.dto.response.OrderResponse;
import com.example.eopms.domain.entity.Order;
import com.example.eopms.domain.enums.OrderStatus;
import com.example.eopms.domain.entity.User;
import com.example.eopms.exception.BusinessException;
import com.example.eopms.exception.ResourceNotFountException;
import com.example.eopms.repository.OrderRepository;
import com.example.eopms.repository.UserRepository;
import com.example.eopms.security.CustomUserDetails;
import com.example.eopms.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.weaver.ast.Or;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
//    private final Logger logger = LoggerFactory.getLogger(OrderServiceImpl.class);

    @Override
    public OrderResponse createOrder(CustomUserDetails userDetails, OrderRequest orderRequest) {

        log.info("Creating order for userId= {}", userDetails.getUsername());

        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(()-> new ResourceNotFountException(MessageConstants.USER_NOT_FOUND));

        Order order = new Order();
        order.setOrderNumber(UUID.randomUUID().toString());
//        order.setOrderStatus(OrderStatus.PAYMENT_PENDING);
        order.setAmount(orderRequest.amount());
        order.setDescription(orderRequest.description());
        order.setUser(user);
        Order orderSaved = orderRepository.save(order);

        return mapToResponse(orderSaved);
    }

    @Transactional(readOnly = true)
    @Override
    public OrderResponse getOrder(Long orderId) {
        log.info("Fetching order {}", orderId);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(()-> new ResourceNotFountException(MessageConstants.ORDER_NOT_FOUND));
        return mapToResponse(order);
    }

    @Override
    public OrderResponse cancelOrder(CustomUserDetails userDetails, Long orderId) {
        log.info("Cancelling order {}", orderId);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(()-> new ResourceNotFountException(MessageConstants.ORDER_NOT_FOUND));

        if (!order.getUser().getEmail().trim().equals(userDetails.getUsername().trim())) {
            throw new BusinessException("You are not authorized to cancel order of another user");
        }
        //        3. Add Custom Exception
        if(!order.getOrderStatus().equals(OrderStatus.PAYMENT_PENDING)) {
           throw new BusinessException(MessageConstants.INVALID_STATE);
        }

            order.setOrderStatus(OrderStatus.CANCELLED);

            return mapToResponse(orderRepository.save(order));

    }

    @Override
    public OrderResponse shipOrder(CustomUserDetails userDetails, Long orderId) {

        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(()-> new ResourceNotFountException(MessageConstants.USER_NOT_FOUND));

        if(!user.getRole().isAdmin()) {
            throw new BusinessException(MessageConstants.UNAUTHORIZED);
        }

        Order order = orderRepository.findById(orderId)
                .orElseThrow(()-> new BusinessException(MessageConstants.ORDER_NOT_FOUND));

        if(!order.getOrderStatus().canBeShipped()){
            throw new BusinessException(MessageConstants.INVALID_STATE);
        }
        order.setOrderStatus(OrderStatus.SHIPPED);

        return mapToResponse(orderRepository.save(order));
    }

//    @Transactional(readOnly = true)
//    @Override
//    public List<OrderResponse> getOrderByUser(CustomUserDetails userDetails) {
//
//        User user = userRepository.findByEmail(userDetails.getUsername())
//                .orElseThrow(()-> new ResourceNotFountException(MessageConstants.USER_NOT_FOUND));
//
//        return orderRepository.findByUserId(user.getId())
//                .stream()
//                .map(this::mapToResponse)
//                .toList();
//    }

    @Transactional(readOnly = true)
    @Override
    public List<OrderResponse> getOrders(CustomUserDetails userDetails) {

        User user = userRepository.findByEmail(userDetails.getUsername().trim())
                .orElseThrow(()-> new ResourceNotFountException(MessageConstants.USER_NOT_FOUND));

        List<Order> orderList = new ArrayList<Order>();

        if(user.getRole().isAdmin()) {
            orderList = orderRepository.findAll();
        } else {
            orderList = orderRepository.findByUserId(user.getId());
        }

        return orderList.stream()
                        .map(this::mapToResponse)
                        .toList();
    }

    public OrderResponse mapToResponse(Order order) {

        return new OrderResponse(
                order.getUser().getEmail(),
                order.getId(),
                order.getOrderNumber(),
                order.getAmount(),
                order.getOrderStatus());
    }
}
