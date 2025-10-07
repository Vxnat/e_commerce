package com.example.e_commerce.service;

import com.example.e_commerce.dto.request.momo.MomoCreatePaymentRequest;
import com.example.e_commerce.dto.request.payment.PaymentCreateRequest;
import com.example.e_commerce.dto.response.momo.MomoCreatePaymentResponse;
import com.example.e_commerce.dto.response.payment.PaymentCallbackResponse;
import com.example.e_commerce.dto.response.payment.PaymentCheckStatusResponse;
import com.example.e_commerce.dto.response.payment.PaymentResponse;
import com.example.e_commerce.dto.response.payment.PaymentSummaryResponse;
import com.example.e_commerce.entity.Order;
import com.example.e_commerce.entity.Payment;
import com.example.e_commerce.entity.User;
import com.example.e_commerce.enums.PaymentMethod;
import com.example.e_commerce.enums.PaymentStatus;
import com.example.e_commerce.exception.AppException;
import com.example.e_commerce.exception.ErrorCode;
import com.example.e_commerce.mapper.PaymentMapper;
import com.example.e_commerce.repository.OrderRepository;
import com.example.e_commerce.repository.PaymentRepository;
import com.example.e_commerce.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@Service
public class PaymentService {
    PaymentRepository paymentRepository;
    OrderRepository orderRepository;
    UserRepository userRepository;
    PaymentMapper paymentMapper;
    MomoService momoService;

    final ObjectMapper objectMapper = new ObjectMapper();


    public PaymentSummaryResponse createPayment(PaymentCreateRequest request){
        Order order = orderRepository.findById(request.getOrderId()).orElseThrow(() -> new AppException(ErrorCode.ORDER_NOT_FOUND));

        this.validateUserOwnership(order);

        // Check payment
        if(paymentRepository.existsByOrder(order))
            throw new AppException(ErrorCode.PAYMENT_ALREADY_EXISTED);

        Payment payment;
        if(request.getPaymentMethod().equalsIgnoreCase(PaymentMethod.MOMO.name())){
            payment = createMomoPayment(request,order);
        }else{
            payment = Payment.builder()
                    .order(order)
                    .paymentMethod(request.getPaymentMethod())
                    .status(PaymentStatus.PENDING)
                    .build();
        }

        paymentRepository.save(payment);

        return PaymentSummaryResponse.builder()
                .id(payment.getId())
                .payUrl(payment.getPayUrl())
                .build();
    }

    public void paymentCallback(Map<String, Object> requestBody) {
        // Get orderId
        PaymentCallbackResponse paymentCallbackResponse = objectMapper.convertValue(requestBody, PaymentCallbackResponse.class);
        String orderId = paymentCallbackResponse.getOrderId().split("-")[0];

        Order order = orderRepository.findById(Long.parseLong(orderId)).orElseThrow(() -> new AppException(ErrorCode.ORDER_NOT_FOUND));

        Payment payment = paymentRepository.findByOrder(order).orElseThrow(() -> new AppException(ErrorCode.PAYMENT_NOT_FOUND));

        // Update payment
        if(paymentCallbackResponse.getResultCode() != 0){
            payment.setStatus(PaymentStatus.FAILED);
        }else{
            payment.setStatus(PaymentStatus.PAID);
            payment.setPaidAt(LocalDateTime.now());
        }

        payment.setTransactionId(paymentCallbackResponse.getTransId());
        paymentRepository.save(payment);
    }

    public PaymentCheckStatusResponse checkStatus(String orderId) {
        Order order = orderRepository.findById(Long.parseLong(orderId))
                .orElseThrow(() -> new AppException(ErrorCode.ORDER_NOT_FOUND));

        this.validateUserOwnership(order);

        var requestBody = momoService.checkTransactionStatus(orderId).getBody();

        return objectMapper.convertValue(requestBody, PaymentCheckStatusResponse.class);
    }

    public PaymentResponse getPayment(Long id){
        String currentUserId = SecurityContextHolder.getContext().getAuthentication().getName();
        Payment payment = paymentRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.PAYMENT_NOT_FOUND));
        if(!payment.getOrder().getUser().getId().equals(currentUserId))
            throw new AppException(ErrorCode.UNAUTHORIZED);

        return paymentMapper.toPaymentResponse(payment);
    }

    public Page<PaymentResponse> getMyPayments(Pageable pageable){
        String currentUserId = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findById(currentUserId).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        return paymentRepository.findAllByUser(user,pageable).map(paymentMapper::toPaymentResponse);
    }

    private Payment createMomoPayment(PaymentCreateRequest request , Order order){
        // Create payment in momo
        ResponseEntity<?> responseEntity = momoService.createPayment(MomoCreatePaymentRequest.builder()
                .orderId(String.valueOf(request.getOrderId()))
                .amount(order.getTotalPrice())
                .build());

        // Get body
        Object body = responseEntity.getBody();

        // Convert
        MomoCreatePaymentResponse momoCreatePaymentResponse = objectMapper.convertValue(body, MomoCreatePaymentResponse.class);

        // Get payUrl
        String payUrl = momoCreatePaymentResponse.getPayUrl();

        return Payment.builder()
                .order(order)
                .paymentMethod(request.getPaymentMethod())
                .status(PaymentStatus.PENDING)
                .transactionId(null)
                .payUrl(payUrl)
                .build();
    }

    private void validateUserOwnership(Order order) {
        String currentUserId = SecurityContextHolder.getContext().getAuthentication().getName();
        if (!order.getUser().getId().equals(currentUserId)) {
            throw new AppException(ErrorCode.UNAUTHORIZED);
        }
    }

}
