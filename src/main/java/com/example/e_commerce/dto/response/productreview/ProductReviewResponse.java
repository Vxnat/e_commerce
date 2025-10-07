package com.example.e_commerce.dto.response.productreview;

import com.example.e_commerce.dto.response.user.UserSummaryResponse;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductReviewResponse {
    Long id;
    UserSummaryResponse user;
    Integer rating;
    String comment;
    LocalDateTime createdAt;
}
