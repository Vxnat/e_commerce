package com.example.e_commerce.dto.response.orderitem;

import com.example.e_commerce.dto.response.order.OrderSummaryResponse;
import com.example.e_commerce.dto.response.product.ProductSummaryResponse;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OrderItemResponse {
    Long id;
    OrderSummaryResponse order;
    ProductSummaryResponse product;
    Double priceAtOrderTime;
    Integer quantity;
}
