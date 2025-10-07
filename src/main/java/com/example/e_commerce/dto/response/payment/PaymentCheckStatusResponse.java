package com.example.e_commerce.dto.response.payment;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentCheckStatusResponse {
    String orderId;
    Integer resultCode;
    String message;
    Long responseTime;
    Long lastUpdated;
}
