package com.example.e_commerce.mapper;

import com.example.e_commerce.dto.request.productreview.ProductReviewCreateRequest;
import com.example.e_commerce.dto.response.productreview.ProductReviewResponse;
import com.example.e_commerce.entity.ProductReview;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductReviewMapper {

    @Mapping(target = "product", ignore = true)
    ProductReview toProductReview(ProductReviewCreateRequest request);

    ProductReviewResponse toProductReviewResponse(ProductReview productReview);
}
