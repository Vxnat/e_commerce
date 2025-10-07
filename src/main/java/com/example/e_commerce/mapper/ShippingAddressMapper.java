package com.example.e_commerce.mapper;

import com.example.e_commerce.dto.request.shippingaddress.ShippingAddressCreateRequest;
import com.example.e_commerce.dto.response.shippingaddress.ShippingAddressResponse;
import com.example.e_commerce.entity.ShippingAddress;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring",
nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE
)
public interface ShippingAddressMapper {

    ShippingAddress toShippingAddress(ShippingAddressCreateRequest request);

    ShippingAddressResponse toShippingAddressResponse(ShippingAddress shippingAddress);

    @Mapping(target = "isDefault", ignore = true)
    void updateShippingAddress(@MappingTarget ShippingAddress shippingAddress , ShippingAddressCreateRequest request);
}
