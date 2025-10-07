package com.example.e_commerce.mapper;

import com.example.e_commerce.dto.request.category.CategoryCreateRequest;
import com.example.e_commerce.dto.response.category.CategoryResponse;
import com.example.e_commerce.entity.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category toCategory(CategoryCreateRequest request);

    CategoryResponse toCategoryResponse(Category category);
}
