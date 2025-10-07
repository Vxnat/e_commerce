package com.example.e_commerce.mapper;

import com.example.e_commerce.dto.request.product.ProductCreateRequest;
import com.example.e_commerce.dto.request.product.ProductUpdateRequest;
import com.example.e_commerce.dto.response.product.ProductResponse;
import com.example.e_commerce.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring",
nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE
)
public interface ProductMapper {

    @Mapping(target = "category", ignore = true)
    Product toProduct(ProductCreateRequest request);

    ProductResponse toProductResponse(Product product);

    void updateProduct(@MappingTarget Product product, ProductUpdateRequest request);
}
