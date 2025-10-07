package com.example.e_commerce.dto.request.cartitem;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CartItemCreateRequest {
    Long id;
    Long productId;
    Integer quantity;
}
