package com.lifelink.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications", indexes = @Index(columnList = "recipient_id,is_read"))
@Getter @Setter @NoArgsConstructor
public class Notification {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false) @JoinColumn(name = "recipient_id")
    private User recipient;
    @ManyToOne @JoinColumn(name = "request_id")
    private BloodRequest request;
    @Column(nullable = false, length = 500)
    private String message;
    @Column(name = "is_read", nullable = false)
    private boolean read = false;
    private LocalDateTime createdAt = LocalDateTime.now();
}
