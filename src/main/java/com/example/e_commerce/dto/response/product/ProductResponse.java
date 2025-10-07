package com.example.e_commerce.dto.response.product;

import com.example.e_commerce.entity.Category;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductResponse {
    Long id;
    String name;
    String description;
    Double price;
    int stock;
    String imageUrl;
    Category category;
    Double avgRating;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
}
