package com.example.e_commerce.dto.response.orderitem;

import com.example.e_commerce.dto.response.product.ProductSummaryResponse;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OrderItemSummaryResponse {
    Long id;
    ProductSummaryResponse product;
    Double priceAtOrderTime;
    Integer quantity;
}
