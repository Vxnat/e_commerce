package com.example.e_commerce.service;

import com.example.e_commerce.dto.request.product.ProductCreateRequest;
import com.example.e_commerce.dto.request.product.ProductFilterRequest;
import com.example.e_commerce.dto.request.product.ProductUpdateRequest;
import com.example.e_commerce.dto.response.product.ProductResponse;
import com.example.e_commerce.entity.Category;
import com.example.e_commerce.entity.Product;
import com.example.e_commerce.entity.ProductReview;
import com.example.e_commerce.exception.AppException;
import com.example.e_commerce.exception.ErrorCode;
import com.example.e_commerce.mapper.ProductMapper;
import com.example.e_commerce.repository.CategoryRepository;
import com.example.e_commerce.repository.ProductRepository;
import com.example.e_commerce.repository.ProductReviewRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@Service
public class ProductService {

    ProductRepository productRepository;
    ProductMapper productMapper;
    CategoryRepository categoryRepository;
    ProductReviewRepository productReviewRepository;

    @PreAuthorize("hasRole('ADMIN')")
    public ProductResponse createProduct(ProductCreateRequest request){
        Product product = productMapper.toProduct(request);
        if(request.getCategoryId() != null)
            product.setCategory(categoryRepository.findById(request.getCategoryId()).orElseThrow(()->new AppException(ErrorCode.CATEGORY_NOT_FOUND)));

        return productMapper.toProductResponse(productRepository.save(product));
    }

    @PreAuthorize("hasRole('ADMIN')")
    public ProductResponse updateProduct(Long id, ProductUpdateRequest request) {
        Product p = productRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));

        productMapper.updateProduct(p, request);

        return productMapper.toProductResponse(productRepository.save(p));
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void deleteProduct(Long id){
        if(!productRepository.existsById(id)) throw new AppException(ErrorCode.PRODUCT_NOT_FOUND);
        productRepository.deleteById(id);
    }

    public ProductResponse getProduct(Long id){
        return this.toProductResponse(productRepository.findById(id).orElseThrow(()->new AppException(ErrorCode.PRODUCT_NOT_FOUND)));
    }

    public Page<ProductResponse> getProducts(ProductFilterRequest request, int page , int size) {
        Sort sort = Sort.by("createdAt").descending();

        if (!isInvalidSort(request.getSortPrice())) {
            if (request.getSortPrice().equalsIgnoreCase("desc")) {
                sort = Sort.by("price").descending();
            } else {
                sort = Sort.by("price").ascending();
            }
        }

        Pageable pageable = PageRequest.of(page - 1, size, sort);

        Category category = null;
        if (isValid(request.getCategoryId())) {
            category = categoryRepository.findById(Long.parseLong(request.getCategoryId()))
                    .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));
        }

        String keyword = isValid(request.getKeyword()) ? request.getKeyword().trim() : null;

        return productRepository
                .findAll(category, keyword, pageable)
                .map(this::toProductResponse);
    }

    private boolean isValid(String s) {
        return s != null && !s.trim().isEmpty();
    }

    private boolean isInvalidSort(String sort) {
        return sort == null || "default".equalsIgnoreCase(sort);
    }

    private ProductResponse toProductResponse(Product product){
        ProductResponse productResponse = productMapper.toProductResponse(product);
        Double avgRating = productReviewRepository.findAverageRatingByProduct(product);
        productResponse.setAvgRating(avgRating != null ? avgRating : 0.0);

        return productResponse;
    }

}
