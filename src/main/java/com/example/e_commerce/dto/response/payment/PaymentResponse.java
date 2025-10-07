package com.example.e_commerce.dto.response.payment;

import com.example.e_commerce.dto.response.order.OrderDetailResponse;
import com.example.e_commerce.enums.PaymentStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PaymentResponse {
    Long id;
    OrderDetailResponse order;
    String paymentMethod;
    String transactionId;
    PaymentStatus status;
    String payUrl;
    LocalDateTime paidAt;
}
