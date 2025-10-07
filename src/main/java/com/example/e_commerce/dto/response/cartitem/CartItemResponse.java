package com.example.e_commerce.dto.response.cartitem;

import com.example.e_commerce.dto.response.product.ProductSummaryResponse;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CartItemResponse {
    Long id;
    ProductSummaryResponse product;
    Integer quantity;
}
