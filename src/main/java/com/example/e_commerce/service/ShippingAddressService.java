package com.example.e_commerce.service;

import com.example.e_commerce.dto.request.shippingaddress.ShippingAddressCreateRequest;
import com.example.e_commerce.dto.response.shippingaddress.ShippingAddressResponse;
import com.example.e_commerce.entity.ShippingAddress;
import com.example.e_commerce.entity.User;
import com.example.e_commerce.exception.AppException;
import com.example.e_commerce.exception.ErrorCode;
import com.example.e_commerce.mapper.ShippingAddressMapper;
import com.example.e_commerce.repository.ShippingAddressRepository;
import com.example.e_commerce.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@Service
public class ShippingAddressService {

    ShippingAddressRepository shippingAddressRepository;
    UserRepository userRepository;
    ShippingAddressMapper shippingAddressMapper;

    public ShippingAddressResponse createShippingAddress(ShippingAddressCreateRequest request) {
        String currentUserId = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findById(currentUserId).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        ShippingAddress shippingAddress = shippingAddressMapper.toShippingAddress(request);
        shippingAddress.setUser(user);
        if(request.getIsDefault()){
            unsetDefaultShippingAddressIfExists(user);
        }

        return shippingAddressMapper.toShippingAddressResponse(shippingAddressRepository.save(shippingAddress));
    }

    public ShippingAddressResponse updateShippingAddress(Long id, ShippingAddressCreateRequest request) {
        String currentUserId = SecurityContextHolder.getContext().getAuthentication().getName();
        ShippingAddress shippingAddress = shippingAddressRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.SHIPPING_ADDRESS_NOT_FOUND));
        if(!shippingAddress.getUser().getId().equals(currentUserId)) throw new AppException(ErrorCode.UNAUTHORIZED);
        User user = userRepository.findById(currentUserId).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        if(Boolean.TRUE.equals(request.getIsDefault())){
            unsetDefaultShippingAddressIfExists(user);
            shippingAddress.setIsDefault(true);
        }
        shippingAddressMapper.updateShippingAddress(shippingAddress, request);
        return shippingAddressMapper.toShippingAddressResponse(shippingAddressRepository.save(shippingAddress));
    }

    public void deleteShippingAddress(Long id) {
        String currentUserId = SecurityContextHolder.getContext().getAuthentication().getName();
        ShippingAddress shippingAddress = shippingAddressRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.SHIPPING_ADDRESS_NOT_FOUND));
        if(!shippingAddress.getUser().getId().equals(currentUserId)) throw new AppException(ErrorCode.UNAUTHORIZED);
        shippingAddressRepository.delete(shippingAddress);

        User user = userRepository.findById(currentUserId).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        ShippingAddress s = shippingAddressRepository.findAllByUserOrderByIdDesc(user).stream().findFirst().orElse(null);
        if(s != null){
            s.setIsDefault(true);
            shippingAddressRepository.save(s);
        }
    }

    public Page<ShippingAddressResponse> getMyShippingAddresses(Pageable pageable) {
        String currentUserId = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findById(currentUserId).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        return shippingAddressRepository.findAllByUser(user, pageable).map(shippingAddressMapper::toShippingAddressResponse);
    }
    public void setDefaultShippingAddress(Long id) {
        String currentUserId = SecurityContextHolder.getContext().getAuthentication().getName();

        ShippingAddress shippingAddress = shippingAddressRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.SHIPPING_ADDRESS_NOT_FOUND));
        if(!shippingAddress.getUser().getId().equals(currentUserId)) throw new AppException(ErrorCode.UNAUTHORIZED);
        User user = userRepository.findById(currentUserId).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        shippingAddress.setIsDefault(true);
        unsetDefaultShippingAddressIfExists(user);
        shippingAddressRepository.save(shippingAddress);
    }

    private void unsetDefaultShippingAddressIfExists(User user) {
        ShippingAddress defaultShippingAddress = shippingAddressRepository.findByUserAndIsDefault(user, true).orElse(null);
        if (defaultShippingAddress != null) {
            defaultShippingAddress.setIsDefault(false);
            shippingAddressRepository.save(defaultShippingAddress);
        }
    }

}
