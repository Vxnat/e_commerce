package com.example.e_commerce.dto.request.product;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductUpdateRequest {
    String name;
    String description;
    Double price;
    int stock;
    String imageUrl;
    Long categoryId;
    LocalDateTime updatedAt = LocalDateTime.now();
}
