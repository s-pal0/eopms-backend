package com.example.eopms.service.impl;

import com.example.eopms.constant.MessageConstants;
import com.example.eopms.domain.entity.User;
import com.example.eopms.dto.request.PaymentRequest;
import com.example.eopms.dto.response.PaymentResponse;
import com.example.eopms.domain.entity.Order;
import com.example.eopms.domain.enums.OrderStatus;
import com.example.eopms.domain.entity.Payment;
import com.example.eopms.domain.enums.PaymentStatus;
import com.example.eopms.exception.BusinessException;
import com.example.eopms.exception.ResourceNotFountException;
import com.example.eopms.repository.OrderRepository;
import com.example.eopms.repository.PaymentRepository;
import com.example.eopms.repository.UserRepository;
import com.example.eopms.security.CustomUserDetails;
import com.example.eopms.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private  final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;
//    private final Logger logger  = LoggerFactory.getLogger(PaymentServiceImpl.class);

    @Override
    public PaymentResponse processPayment(CustomUserDetails userDetails, PaymentRequest paymentRequest) {
        log.info("Processing payment");

        User user =  userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(()-> new ResourceNotFountException(MessageConstants.USER_NOT_FOUND));

        Order order = orderRepository.findById(paymentRequest.orderId())
                .orElseThrow(()-> new ResourceNotFountException(MessageConstants.ORDER_NOT_FOUND));

        if(!order.getOrderStatus().canBePaid()){
            throw new BusinessException(MessageConstants.INVALID_STATE);
        }

        Payment payment = new Payment();
        payment.setAmount(order.getAmount());
//        if(Math.random() < 0.5) {
//            payment.setPaymentStatus(PaymentStatus.FAIL);
//            order.setOrderStatus(OrderStatus.PAYMENT_PENDING);
//        } else {
            payment.setPaymentStatus(PaymentStatus.SUCCESS);
            order.setOrderStatus(OrderStatus.PAID);
//        }
        payment.setOrder(order);
        payment.setTransactionId(paymentRequest.transactionId());

        Payment savedPayment = paymentRepository.save(payment);

        return mapToResponse(savedPayment, order);
    }

    private PaymentResponse mapToResponse(Payment payment, Order order) {

        return new PaymentResponse(
                payment.getPaymentId(),
                order.getId(),
                payment.getPaymentStatus());
    }
}
