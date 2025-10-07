package com.example.e_commerce.service;

import com.example.e_commerce.dto.request.productreview.ProductReviewCreateRequest;
import com.example.e_commerce.dto.response.productreview.ProductReviewResponse;
import com.example.e_commerce.entity.Product;
import com.example.e_commerce.entity.ProductReview;
import com.example.e_commerce.entity.User;
import com.example.e_commerce.exception.AppException;
import com.example.e_commerce.exception.ErrorCode;
import com.example.e_commerce.mapper.ProductMapper;
import com.example.e_commerce.mapper.ProductReviewMapper;
import com.example.e_commerce.repository.ProductRepository;
import com.example.e_commerce.repository.ProductReviewRepository;
import com.example.e_commerce.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@Service
public class ProductReviewService {
    ProductReviewRepository productReviewRepository;
    ProductReviewMapper productReviewMapper;
    UserRepository userRepository;
    ProductRepository productRepository;

    public ProductReviewResponse createProductReview(ProductReviewCreateRequest request) {
        String currentUserId = SecurityContextHolder.getContext().getAuthentication().getName();

        User user = userRepository.findById(currentUserId).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        Product product = productRepository.findById(request.getProductId()).orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));
        ProductReview productReview = productReviewMapper.toProductReview(request);
        productReview.setUser(user);
        productReview.setProduct(product);

        return productReviewMapper.toProductReviewResponse(productReviewRepository.save(productReview));
    }

    public Page<ProductReviewResponse> getReviewsByProductId(Long productId, Pageable pageable){
        Product product = productRepository.findById(productId).orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));
        return productReviewRepository.findAllByProduct(product,pageable).map(productReviewMapper::toProductReviewResponse);
    }
}
