package com.example.e_commerce.service;

import com.example.e_commerce.dto.request.order.OrderCreateRequest;
import com.example.e_commerce.dto.request.payment.PaymentCreateRequest;
import com.example.e_commerce.dto.response.order.OrderDetailResponse;
import com.example.e_commerce.dto.response.order.OrderResponse;
import com.example.e_commerce.dto.response.payment.PaymentSummaryResponse;
import com.example.e_commerce.entity.CartItem;
import com.example.e_commerce.entity.Order;
import com.example.e_commerce.entity.OrderItem;
import com.example.e_commerce.entity.User;
import com.example.e_commerce.enums.PaymentMethod;
import com.example.e_commerce.exception.AppException;
import com.example.e_commerce.exception.ErrorCode;
import com.example.e_commerce.mapper.OrderMapper;
import com.example.e_commerce.repository.CartItemRepository;
import com.example.e_commerce.repository.OrderRepository;
import com.example.e_commerce.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@Service
public class OrderService {

    OrderRepository orderRepository;
    UserRepository userRepository;
    CartItemRepository cartItemRepository;
    OrderMapper orderMapper;
    PaymentService paymentService;

    public PaymentSummaryResponse createOrder(OrderCreateRequest request) {
        String currentUserId = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findById(currentUserId).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        Double totalPrice = 0.0;

        List<CartItem> cartItems = cartItemRepository.findAllById(request.getCartItemIds());

        // Check if cart items are empty
        if(CollectionUtils.isEmpty(cartItems))
            throw new AppException(ErrorCode.CART_ITEMS_EMPTY);

        PaymentMethod paymentMethod;
        try {
            paymentMethod = PaymentMethod.valueOf(request.getPaymentMethod().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new AppException(ErrorCode.INVALID_PAYMENT_METHOD);
        }

        for (CartItem cartItem : cartItems) {
            // Check if user owns the cart items
            if (!cartItem.getUser().getId().equals(currentUserId)) {
                throw new AppException(ErrorCode.UNAUTHORIZED);
            }

            // Check if stock is enough
            if(cartItem.getQuantity() > cartItem.getProduct().getStock()) {
                throw new AppException(ErrorCode.OUT_OF_STOCK);
            }

            // Sum total price
            totalPrice += cartItem.getProduct().getPrice() * cartItem.getQuantity();
        }

        // Create order
        Order order = Order.builder()
                .user(user)
                .totalPrice(totalPrice)
                .shippingAddress(request.getShippingAddress())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        // Create order items
        List<OrderItem> orderItems = cartItems.stream().map(cartItem -> OrderItem.builder()
                .order(order)
                .product(cartItem.getProduct())
                .priceAtOrderTime(cartItem.getProduct().getPrice())
                .quantity(cartItem.getQuantity())
                .build()).toList();

        // Set order items
        order.setItems(orderItems);

        // Delete cart items
        cartItemRepository.deleteAllById(request.getCartItemIds());

        Order newOrder = orderRepository.save(order);

        return paymentService.createPayment(PaymentCreateRequest.builder()
                .paymentMethod(paymentMethod.name())
                .orderId(newOrder.getId())
                .build());
    }

    public OrderDetailResponse getMyOrder(Long orderId) {
        String currentUserId = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findById(currentUserId).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new AppException(ErrorCode.ORDER_NOT_FOUND));
        if (!order.getUser().getId().equals(user.getId())) {
            throw new AppException(ErrorCode.UNAUTHORIZED);
        }
        return this.toOrderDetailResponse(order);
    }

    public Page<OrderResponse> getMyOrders(Pageable pageable) {
        String currentUserId = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findById(currentUserId).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        return orderRepository.findAllByUser(user, pageable).map(this::toOrderResponse);
    }

    private OrderResponse toOrderResponse(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .totalPrice(order.getTotalPrice())
                .paymentMethod(order.getPayment().getPaymentMethod())
                .paymentStatus(order.getPayment().getStatus().name())
                .createdAt(order.getCreatedAt())
                .build();
    }

    private OrderDetailResponse toOrderDetailResponse(Order order) {
        OrderDetailResponse orderDetailResponse = orderMapper.toOrderDetailResponse(order);
        orderDetailResponse.setPaymentMethod(order.getPayment().getPaymentMethod());
        orderDetailResponse.setPaymentStatus(order.getPayment().getStatus().name());
        orderDetailResponse.setPaidAt(order.getPayment().getPaidAt());
        return orderDetailResponse;
    }
}
