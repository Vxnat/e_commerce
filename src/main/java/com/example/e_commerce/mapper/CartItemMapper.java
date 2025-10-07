package com.example.e_commerce.mapper;

import com.example.e_commerce.dto.request.cartitem.CartItemCreateRequest;
import com.example.e_commerce.dto.request.cartitem.CartItemUpdateRequest;
import com.example.e_commerce.dto.response.cartitem.CartItemResponse;
import com.example.e_commerce.entity.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring",
    nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE
)
public interface CartItemMapper {

    @Mapping(target = "product", ignore = true)
    CartItem toCartItem(CartItemCreateRequest request);

    CartItemResponse toCartItemResponse(CartItem cartItem);

    void updateCartItem(@MappingTarget CartItem cartItem, CartItemUpdateRequest request);
}
