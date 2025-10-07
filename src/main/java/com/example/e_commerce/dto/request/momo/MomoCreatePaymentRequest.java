package com.example.e_commerce.dto.request.momo;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MomoCreatePaymentRequest {
    Double amount;
    String orderId;
}
