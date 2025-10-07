package com.example.e_commerce.controller;

import com.example.e_commerce.dto.request.productreview.ProductReviewCreateRequest;
import com.example.e_commerce.dto.response.ApiResponse;
import com.example.e_commerce.dto.response.productreview.ProductReviewResponse;
import com.example.e_commerce.service.ProductReviewService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/product-reviews")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@RestController
public class ProductReviewController {

    ProductReviewService productReviewService;

    @PostMapping
    ApiResponse<ProductReviewResponse> createProductReview(@RequestBody ProductReviewCreateRequest request) {
        return ApiResponse.<ProductReviewResponse>builder()
                .code(1000)
                .result(productReviewService.createProductReview(request))
                .build();
    }

    @GetMapping("/product/{id}")
    ApiResponse<Page<ProductReviewResponse>> getReviewsByProductId(
            @PathVariable Long id,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page - 1, size, Sort.by("createdAt").descending());
        return ApiResponse.<Page<ProductReviewResponse>>builder()
                .code(1000)
                .result(productReviewService.getReviewsByProductId(id,pageable))
                .build();
    }
}
