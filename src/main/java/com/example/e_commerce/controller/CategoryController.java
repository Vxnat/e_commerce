package com.example.e_commerce.controller;

import com.example.e_commerce.dto.request.category.CategoryCreateRequest;
import com.example.e_commerce.dto.response.ApiResponse;
import com.example.e_commerce.dto.response.category.CategoryResponse;
import com.example.e_commerce.service.CategoryService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/categories")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@RestController
public class CategoryController {

    CategoryService categoryService;

    @PostMapping
    ApiResponse<CategoryResponse> addCategory(@RequestBody CategoryCreateRequest request){
        return ApiResponse.<CategoryResponse>builder()
                .code(1000)
                .result(categoryService.addCategory(request))
                .build();
    }

    @GetMapping
    ApiResponse<List<CategoryResponse>> getCategories(){
        return ApiResponse.<List<CategoryResponse>>builder()
                .code(1000)
                .result(categoryService.getCategories())
                .build();
    }
}
