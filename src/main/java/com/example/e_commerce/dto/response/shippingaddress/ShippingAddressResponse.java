package com.example.e_commerce.dto.response.shippingaddress;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ShippingAddressResponse {
    Long id;
    String recipientName;
    String phone;
    String address;
    Boolean isDefault;
}
