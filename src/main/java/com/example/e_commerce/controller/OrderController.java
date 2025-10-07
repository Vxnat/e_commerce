package com.example.e_commerce.controller;

import com.example.e_commerce.dto.request.order.OrderCreateRequest;
import com.example.e_commerce.dto.response.ApiResponse;
import com.example.e_commerce.dto.response.order.OrderDetailResponse;
import com.example.e_commerce.dto.response.order.OrderResponse;
import com.example.e_commerce.dto.response.payment.PaymentSummaryResponse;
import com.example.e_commerce.service.OrderService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/orders")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@RestController
public class OrderController {

    OrderService orderService;

    @PostMapping
    ApiResponse<PaymentSummaryResponse> createOrder(@RequestBody OrderCreateRequest request) {
        return ApiResponse.<PaymentSummaryResponse>builder()
                .code(1000)
                .result(orderService.createOrder(request))
                .build();
    }

    @GetMapping("/{id}")
    ApiResponse<OrderDetailResponse> getMyOrder(@PathVariable Long id) {
        return ApiResponse.<OrderDetailResponse>builder()
                .code(1000)
                .result(orderService.getMyOrder(id))
                .build();
    }

    @GetMapping("/me")
    ApiResponse<Page<OrderResponse>> getMyOrders(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page - 1, size, Sort.by("createdAt").descending());
        return ApiResponse.<Page<OrderResponse>>builder()
                .code(1000)
                .result(orderService.getMyOrders(pageable))
                .build();
    }
}
