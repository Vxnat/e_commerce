package com.example.e_commerce.controller;

import com.example.e_commerce.dto.request.payment.PaymentCreateRequest;
import com.example.e_commerce.dto.response.ApiResponse;
import com.example.e_commerce.dto.response.payment.PaymentResponse;
import com.example.e_commerce.dto.response.payment.PaymentSummaryResponse;
import com.example.e_commerce.service.PaymentService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RequestMapping("/payments")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@RestController
public class PaymentController {
    PaymentService paymentService;

    @PostMapping
    ApiResponse<PaymentSummaryResponse> createPayment(@RequestBody PaymentCreateRequest request){
        return ApiResponse.<PaymentSummaryResponse>builder()
                .code(1000)
                .result(paymentService.createPayment(request))
                .build();
    }

    @PostMapping("/callback")
    ApiResponse<?> paymentCallback(@RequestBody Map<String, Object> requestBody){
        paymentService.paymentCallback(requestBody);
        return ApiResponse.<Object>builder()
                .code(1000)
                .build();
    }

    @PostMapping("/check-status/{orderId}")
    ApiResponse<?> checkTransactionStatus(@PathVariable String orderId){
        return ApiResponse.<Object>builder()
                .code(1000)
                .result(paymentService.checkStatus(orderId))
                .build();
    }

    @GetMapping("/{id}")
    ApiResponse<PaymentResponse> getPayment(@PathVariable Long id){
        return ApiResponse.<PaymentResponse>builder()
                .code(1000)
                .result(paymentService.getPayment(id))
                .build();
    }


    @GetMapping("/me")
    ApiResponse<Page<PaymentResponse>> getMyPayments(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        Pageable pageable = PageRequest.of(page - 1, size, Sort.by("id").descending());
        return ApiResponse.<Page<PaymentResponse>>builder()
                .code(1000)
                .result(paymentService.getMyPayments(pageable))
                .build();
    }
}
