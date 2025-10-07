package com.example.e_commerce.controller;

import com.example.e_commerce.dto.request.product.ProductCreateRequest;
import com.example.e_commerce.dto.request.product.ProductFilterRequest;
import com.example.e_commerce.dto.request.product.ProductUpdateRequest;
import com.example.e_commerce.dto.response.ApiResponse;
import com.example.e_commerce.dto.response.product.ProductResponse;
import com.example.e_commerce.service.ProductService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/products")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@RestController
public class ProductController {

    ProductService productService;

    @PostMapping
    ApiResponse<ProductResponse> createProduct(@RequestBody ProductCreateRequest request){
        return ApiResponse.<ProductResponse>builder()
                .code(1000)
                .result(productService.createProduct(request))
                .build();
    }

    @PutMapping("/{id}")
    ApiResponse<ProductResponse> updateProduct(@PathVariable Long id, @RequestBody ProductUpdateRequest request){
        return ApiResponse.<ProductResponse>builder()
                .code(1000)
                .result(productService.updateProduct(id, request))
                .build();
    }

    @DeleteMapping("/{id}")
    ApiResponse<Void> deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
        return ApiResponse.<Void>builder()
                .code(1000)
                .build();
    }

    @GetMapping
    ApiResponse<Page<ProductResponse>> getProducts(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String categoryId,
            @RequestParam(required = false) String priceSort,
            @RequestParam(required = false) String keyword

    ) {
        return ApiResponse.<Page<ProductResponse>>builder()
                .code(1000)
                .result(productService.getProducts(ProductFilterRequest.builder()
                                .categoryId(categoryId)
                                .sortPrice(priceSort)
                                .keyword(keyword)
                        .build(),page,size))
                .build();
    }

    @GetMapping("/{id}")
    ApiResponse<ProductResponse> getProduct(@PathVariable Long id) {
        return ApiResponse.<ProductResponse>builder()
                .code(1000)
                .result(productService.getProduct(id))
                .build();
    }
}
