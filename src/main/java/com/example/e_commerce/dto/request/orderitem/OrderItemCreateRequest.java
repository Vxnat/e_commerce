package com.example.e_commerce.dto.request.orderitem;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OrderItemCreateRequest {
    Long orderId;
    Long productId;
    Double priceAtOrderTime;
    Integer quantity;
}
