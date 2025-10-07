package com.example.e_commerce.dto.response.order;

import com.example.e_commerce.dto.response.orderitem.OrderItemSummaryResponse;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OrderDetailResponse {
    Long id;
    Double totalPrice;
    String phone;
    String paymentMethod;
    String paymentStatus;
    String shippingAddress;
    LocalDateTime createdAt;
    LocalDateTime paidAt;
    List<OrderItemSummaryResponse> items;
}
