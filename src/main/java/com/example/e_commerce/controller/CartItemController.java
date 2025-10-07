package com.example.e_commerce.controller;

import com.example.e_commerce.dto.request.cartitem.CartItemCreateRequest;
import com.example.e_commerce.dto.request.cartitem.CartItemUpdateRequest;
import com.example.e_commerce.dto.response.ApiResponse;
import com.example.e_commerce.dto.response.cartitem.CartItemResponse;
import com.example.e_commerce.service.CartItemService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/cart-items")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@RestController
public class CartItemController {

    CartItemService cartItemService;

    @PostMapping
    ApiResponse<CartItemResponse> createCartItem(@RequestBody CartItemCreateRequest request) {
        return ApiResponse.<CartItemResponse>builder()
                .code(1000)
                .result(cartItemService.createCartItem(request))
                .build();
    }

    @PutMapping("/{id}")
    ApiResponse<CartItemResponse> updateCartItem(@PathVariable Long id, @RequestBody CartItemUpdateRequest request) {
        return ApiResponse.<CartItemResponse>builder()
                .code(1000)
                .result(cartItemService.updateCartItem(id, request))
                .build();
    }

    @DeleteMapping("/{id}")
    ApiResponse<Void> deleteCartItem(@PathVariable Long id) {
        cartItemService.deleteCartItem(id);
        return ApiResponse.<Void>builder()
                .code(1000)
                .build();
    }

    @GetMapping("/me")
    ApiResponse<List<CartItemResponse>> getMyCartItems() {
        return ApiResponse.<List<CartItemResponse>>builder()
                .code(1000)
                .result(cartItemService.getMyCartItems())
                .build();
    }
}
