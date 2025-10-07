package com.example.e_commerce.mapper;

import com.example.e_commerce.dto.request.payment.PaymentCreateRequest;
import com.example.e_commerce.dto.response.payment.PaymentResponse;
import com.example.e_commerce.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    @Mapping(target = "order",ignore = true)
    Payment toPayment(PaymentCreateRequest request);

    PaymentResponse toPaymentResponse(Payment payment);
}
