package com.example.e_commerce.controller;

import com.example.e_commerce.dto.request.shippingaddress.ShippingAddressCreateRequest;
import com.example.e_commerce.dto.response.ApiResponse;
import com.example.e_commerce.dto.response.shippingaddress.ShippingAddressResponse;
import com.example.e_commerce.service.ShippingAddressService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/shipping-addresses")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@RestController
public class ShippingAddressController {

    ShippingAddressService shippingAddressService;

    @PostMapping
    ApiResponse<ShippingAddressResponse> createShippingAddress(@RequestBody ShippingAddressCreateRequest request) {
        return ApiResponse.<ShippingAddressResponse>builder()
                .code(1000)
                .result(shippingAddressService.createShippingAddress(request))
                .build();
    }

    @GetMapping("/me")
    ApiResponse<Page<ShippingAddressResponse>> getMyShippingAddresses(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        Pageable pageable = PageRequest.of(page - 1, size, Sort.by("isDefault").descending());
        return ApiResponse.<Page<ShippingAddressResponse>>builder()
                .code(1000)
                .result(shippingAddressService.getMyShippingAddresses(pageable))
                .build();
    }

    @PutMapping("/{id}")
    ApiResponse<ShippingAddressResponse> updateShippingAddress(@PathVariable Long id, @RequestBody ShippingAddressCreateRequest request) {
        return ApiResponse.<ShippingAddressResponse>builder()
                .code(1000)
                .result(shippingAddressService.updateShippingAddress(id, request))
                .build();
    }

    @PutMapping("/{id}/default")
    ApiResponse<Void> setDefaultShippingAddress(@PathVariable Long id){
        shippingAddressService.setDefaultShippingAddress(id);
        return ApiResponse.<Void>builder()
                .code(1000)
                .build();
    }

    @DeleteMapping("/{id}")
    ApiResponse<Void> deleteShippingAddress(@PathVariable Long id) {
        shippingAddressService.deleteShippingAddress(id);
        return ApiResponse.<Void>builder()
                .code(1000)
                .build();
    }

}
