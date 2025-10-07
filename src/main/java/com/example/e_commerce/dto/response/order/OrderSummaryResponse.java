package com.example.e_commerce.dto.response.order;

import com.example.e_commerce.dto.response.user.UserSummaryResponse;
import com.example.e_commerce.entity.OrderItem;
import com.example.e_commerce.enums.OrderStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OrderSummaryResponse {
    Long id;
}
