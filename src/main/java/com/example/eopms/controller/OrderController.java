package com.example.eopms.controller;

import com.example.eopms.dto.request.OrderRequest;
import com.example.eopms.dto.response.OrderResponse;
import com.example.eopms.security.CustomUserDetails;
import com.example.eopms.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping("/create")
    public ResponseEntity<OrderResponse> create(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody OrderRequest request
    ) {
        System.out.println(" Create Order Email" + userDetails.getUsername());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(orderService.createOrder(userDetails, request));
    }

    @PutMapping("/{oId}/cancel")
    public ResponseEntity<OrderResponse> cancel(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable("oId") Long orderId

    ) {
    return ResponseEntity.ok(orderService.cancelOrder(userDetails, orderId));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{oId}/ship")
    public ResponseEntity<OrderResponse> ship(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable("oId") Long orderId
    ) {

        return ResponseEntity.ok(orderService.shipOrder(userDetails, orderId));
    }

    @GetMapping("/{oId}")
    public ResponseEntity<OrderResponse> get(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable("oId") Long orderId
    ) {
        return ResponseEntity.ok(orderService.getOrder(orderId));
    }

//    @PreAuthorize("hasRole('CUSTOMER')")
//    @GetMapping()
//    public ResponseEntity<List<OrderResponse>> getOrderByUser(
//            @AuthenticationPrincipal CustomUserDetails userDetails
//    ) {
//        return ResponseEntity.ok(orderService.getOrderByUser(userDetails));
//    }

//    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/list")
    public ResponseEntity<List<OrderResponse>> getOrders(
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        return ResponseEntity.ok(orderService.getOrders(userDetails));
    }
}
