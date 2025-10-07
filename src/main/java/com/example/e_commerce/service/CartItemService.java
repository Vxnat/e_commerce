package com.example.e_commerce.service;

import com.example.e_commerce.dto.request.cartitem.CartItemCreateRequest;
import com.example.e_commerce.dto.request.cartitem.CartItemUpdateRequest;
import com.example.e_commerce.dto.response.cartitem.CartItemResponse;
import com.example.e_commerce.entity.CartItem;
import com.example.e_commerce.entity.Product;
import com.example.e_commerce.entity.User;
import com.example.e_commerce.exception.AppException;
import com.example.e_commerce.exception.ErrorCode;
import com.example.e_commerce.mapper.CartItemMapper;
import com.example.e_commerce.repository.CartItemRepository;
import com.example.e_commerce.repository.ProductRepository;
import com.example.e_commerce.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@Service
public class CartItemService {

    CartItemRepository cartItemRepository;
    UserRepository userRepository;
    ProductRepository productRepository;
    CartItemMapper cartItemMapper;

    public CartItemResponse createCartItem(CartItemCreateRequest request) {
        String currentUserId = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findById(currentUserId).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        Product product = productRepository.findById(request.getProductId()).orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));

        CartItem cartItem = cartItemRepository.findByUserAndProduct(user, product).orElse(null);

        if(cartItem != null) {
            cartItem.setQuantity(cartItem.getQuantity() + request.getQuantity());
            // Delete if quantity is less than 1
            if(cartItem.getQuantity() < 1) {
                this.deleteCartItem(cartItem.getId());
                return null;
            }
        }else{
            cartItem = cartItemMapper.toCartItem(request);
            cartItem.setUser(user);
            cartItem.setProduct(product);
        }

        return cartItemMapper.toCartItemResponse(cartItemRepository.save(cartItem));
    }

    public CartItemResponse updateCartItem(Long id, CartItemUpdateRequest request) {
        CartItem cartItem = cartItemRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.CART_ITEM_NOT_FOUND));
        cartItemMapper.updateCartItem(cartItem, request);
        return cartItemMapper.toCartItemResponse(cartItemRepository.save(cartItem));
    }

    public void deleteCartItem(Long id) {
        if(!cartItemRepository.existsById(id)) throw new AppException(ErrorCode.CART_ITEM_NOT_FOUND);
        cartItemRepository.deleteById(id);
    }

    public List<CartItemResponse> getMyCartItems() {
        String currentUserId = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findById(currentUserId).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        return cartItemRepository.findAllByUser(user).stream().map(cartItemMapper::toCartItemResponse).toList();
    }

}
