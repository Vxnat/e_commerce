package com.example.e_commerce.entity;

import com.example.e_commerce.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(name = "payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @OneToOne
    Order order;
    String paymentMethod;
    String transactionId;
    @Enumerated(EnumType.STRING)
    PaymentStatus status;
    String payUrl;
    LocalDateTime paidAt;
}
