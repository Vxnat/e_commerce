package com.example.e_commerce.dto.request.productreview;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductReviewCreateRequest {
    Long productId;
    Integer rating;
    String comment;
    LocalDateTime createdAt = LocalDateTime.now();
}
