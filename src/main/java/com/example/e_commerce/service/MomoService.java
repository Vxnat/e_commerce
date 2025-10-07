package com.example.e_commerce.service;

import com.example.e_commerce.dto.request.momo.MomoCreatePaymentRequest;
import com.example.e_commerce.repository.httpclient.MomoClient;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import javax.xml.bind.DatatypeConverter;

@FieldDefaults(level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
@Service
public class MomoService {

    final MomoClient momoClient;

    @Value("${momo.access-key}")
    String accessKey;
    @Value("${momo.secret-key}")
    String secretKey;
    @Value("${momo.partner-code}")
    String partnerCode;
    @Value("${momo.redirect-url}")
    String redirectUrl;
    @Value("${momo.ipn-url}")
    String ipnUrl;
    @Value("${momo.request-type}")
    String requestType;
    @Value("${momo.order-info}")
    String orderInfo;
    @Value("${momo.lang}")
    String lang;
    @Value("${momo.auto-capture}")
    boolean autoCapture;

    public ResponseEntity<?> createPayment(MomoCreatePaymentRequest request) {
        String amount = String.valueOf(request.getAmount().longValue());
        String orderId = request.getOrderId() + "-" + System.currentTimeMillis();
        String requestId = orderId;
        String extraData = "";

        String rawSignature = String.format(
                "accessKey=%s&amount=%s&extraData=%s&ipnUrl=%s&orderId=%s&orderInfo=%s&partnerCode=%s&redirectUrl=%s&requestId=%s&requestType=%s",
                accessKey, amount, extraData, ipnUrl, orderId, orderInfo, partnerCode, redirectUrl, requestId, requestType
        );

        String signature = hmacSHA256(rawSignature, secretKey);

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("partnerCode", partnerCode);
        requestBody.put("partnerName", "Test");
        requestBody.put("storeId", "MomoTestStore");
        requestBody.put("requestId", requestId);
        requestBody.put("amount", amount);
        requestBody.put("orderId", orderId);
        requestBody.put("orderInfo", orderInfo);
        requestBody.put("redirectUrl", redirectUrl);
        requestBody.put("ipnUrl", ipnUrl);
        requestBody.put("lang", lang);
        requestBody.put("requestType", requestType);
        requestBody.put("autoCapture", autoCapture);
        requestBody.put("extraData", extraData);
        requestBody.put("orderGroupId", "");
        requestBody.put("signature", signature);

        Map<String, Object> response = momoClient.createPayment(requestBody);
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<?> checkTransactionStatus(String orderId) {
        String rawSignature = String.format("accessKey=%s&orderId=%s&partnerCode=%s&requestId=%s",
                accessKey, orderId, partnerCode, orderId);

        String signature = hmacSHA256(rawSignature, secretKey);

        // Nếu hơn 10 giá trị thì p dùng hashmap
        Map<String, Object> requestBody = Map.of(
                "partnerCode", partnerCode,
                "requestId", orderId,
                "orderId", orderId,
                "signature", signature,
                "lang", lang
        );

        Map<String, Object> response = momoClient.queryTransaction(requestBody);
        return ResponseEntity.ok(response);
    }


    private String hmacSHA256(String data, String key) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec secretKeySpec = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            mac.init(secretKeySpec);
            byte[] rawHmac = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
            return DatatypeConverter.printHexBinary(rawHmac).toLowerCase();
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate HMAC SHA256 signature", e);
        }
    }

}
