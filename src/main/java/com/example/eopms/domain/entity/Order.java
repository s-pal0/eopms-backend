package com.example.eopms.domain.entity;

import com.example.eopms.constant.MessageConstants;
import com.example.eopms.domain.enums.OrderStatus;
import com.example.eopms.exception.BusinessException;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "orders")
@Getter
@NoArgsConstructor
public class Order {

    @Id
    @Column(name = "orderId")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_number", nullable = false, unique = true, length = 50)
    private String orderNumber;

    @Column(name= "amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    private OrderStatus orderStatus;

    @Column(name = "description", nullable = true)
    private String description;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Version
    private Long vesion;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Payment payment;

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    public void setOrderStatus(OrderStatus orderStatus) { this.orderStatus = orderStatus; }
    public void setUser(User user) {
        this.user = user;
    }
    public void setPayment(Payment payment) {
        this.payment = payment;
    }
    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }
    public void setDescription(String description) { this.description = description; }

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.orderStatus = OrderStatus.PAYMENT_PENDING;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public void markPaid() {
        if(this.orderStatus != OrderStatus.PAYMENT_PENDING) {
//      Add custom exception message
            throw new BusinessException(MessageConstants.INVALID_STATE);
        }
        this.orderStatus = OrderStatus.PAID;
    }

    public void cancel() {
        if(this.orderStatus != OrderStatus.PAYMENT_PENDING) {
            //      Add custom exception message
            throw new BusinessException(MessageConstants.INVALID_STATE);
        }
        this.orderStatus = OrderStatus.CANCELLED;
    }

    public void ship() {
        if(this.orderStatus != OrderStatus.PAID) {
            //      Add custom exception message
            throw new BusinessException(MessageConstants.INVALID_STATE);
        }
        this.orderStatus = OrderStatus.SHIPPED;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Order order)) return false;
        return Objects.equals(id, order.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
