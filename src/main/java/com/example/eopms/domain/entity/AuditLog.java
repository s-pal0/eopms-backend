package com.example.eopms.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "AuditLog")
@Getter
@NoArgsConstructor
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "audit_id")
    private Long auditLogId;

    @Column(name = "user_name")
    private String userName;

    private String action;

    private String method;

    @Column(name = "acted_at")
    private LocalDateTime actedAt;

    public void setUserName(String userName) {
        this.userName = userName;
    }
    public void setAction(String action) {
        this.action = action;
    }
    public void setMethod(String method) {
        this.method = method;
    }
    public void setActedAt(LocalDateTime actedAt) {
        this.actedAt = actedAt;
    }

    //    @PrePersist
//    public void prePersist() {
//        actedAt = LocalDateTime.now();
//    }
}
