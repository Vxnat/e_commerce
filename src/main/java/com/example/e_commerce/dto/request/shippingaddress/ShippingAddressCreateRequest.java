package com.example.e_commerce.dto.request.shippingaddress;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ShippingAddressCreateRequest {
    String recipientName;
    String phone;
    String address;
    Boolean isDefault;
}
