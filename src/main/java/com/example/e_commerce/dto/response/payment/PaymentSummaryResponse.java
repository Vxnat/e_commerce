package com.example.e_commerce.dto.response.payment;

import lombok.*;
import lombok.experimental.FieldDefaults;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PaymentSummaryResponse {
    Long id;
    String payUrl;
}
