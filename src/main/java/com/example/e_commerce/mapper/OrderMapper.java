package com.example.e_commerce.mapper;

import com.example.e_commerce.dto.request.order.OrderCreateRequest;
import com.example.e_commerce.dto.response.order.OrderDetailResponse;
import com.example.e_commerce.entity.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    Order toOrder(OrderCreateRequest orderCreateRequest);

    OrderDetailResponse toOrderDetailResponse(Order order);
}
