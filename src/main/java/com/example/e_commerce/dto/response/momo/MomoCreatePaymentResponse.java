package com.example.e_commerce.dto.response.momo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonIgnoreProperties(ignoreUnknown = true)
public class MomoCreatePaymentResponse {
    String orderId;
    String payUrl;
    String message;
    Integer resultCode;
}
