package com.example.e_commerce.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
public enum ErrorCode {
    UNCATEGORIZED_EXCEPTION(9999, "Uncategorized error", HttpStatus.INTERNAL_SERVER_ERROR),
    INVALID_KEY(1001, "Uncategorized error", HttpStatus.BAD_REQUEST),
    USER_EXISTED(1002, "User existed", HttpStatus.BAD_REQUEST),
    USERNAME_INVALID(1003, "Username must be at least {min} characters", HttpStatus.BAD_REQUEST),
    INVALID_PASSWORD(1004, "Password must be at least {min} characters", HttpStatus.BAD_REQUEST),
    USER_NOT_EXISTED(1005, "User not existed", HttpStatus.NOT_FOUND),
    UNAUTHENTICATED(1006, "Unauthenticated", HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED(1007, "You do not have permission", HttpStatus.FORBIDDEN),
    INVALID_DOB(1008, "Your age must be at least {min}", HttpStatus.BAD_REQUEST),
    ROLE_NOT_FOUND(1009,"Role not found",HttpStatus.BAD_REQUEST),
    ROLE_EXISTED(1010,"Role existed",HttpStatus.BAD_REQUEST),
    CATEGORY_NOT_FOUND(1011,"Category not found",HttpStatus.BAD_REQUEST),
    CATEGORY_EXISTED(1012,"Category existed",HttpStatus.BAD_REQUEST),
    PRODUCT_NOT_FOUND(1013,"Product not found",HttpStatus.BAD_REQUEST),
    PRODUCT_EXISTED(1014,"Product existed",HttpStatus.BAD_REQUEST),
    ORDER_NOT_FOUND(1015,"Order not found",HttpStatus.BAD_REQUEST),
    ORDER_EXISTED(1016,"Order existed",HttpStatus.BAD_REQUEST),
    ORDER_DETAIL_NOT_FOUND(1017,"Order detail not found",HttpStatus.BAD_REQUEST),
    ORDER_DETAIL_EXISTED(1018,"Order detail existed",HttpStatus.BAD_REQUEST),
    ORDER_DETAIL_QUANTITY_NOT_ENOUGH(1019,"Order detail quantity not enough",HttpStatus.BAD_REQUEST),
    ORDER_STATUS_NOT_FOUND(1020,"Order status not found",HttpStatus.BAD_REQUEST),
    CART_ITEM_NOT_FOUND(1021,"Cart item not found",HttpStatus.BAD_REQUEST),
    CART_ITEM_EXISTED(1022,"Cart item existed",HttpStatus.BAD_REQUEST),
    CART_ITEM_QUANTITY_NOT_ENOUGH(1023,"Cart item quantity not enough",HttpStatus.BAD_REQUEST),
    ORDER_ITEM_NOT_FOUND(1024,"Order item not found",HttpStatus.BAD_REQUEST),
    ORDER_ITEM_EXISTED(1025,"Order item existed",HttpStatus.BAD_REQUEST),
    OUT_OF_STOCK(1026,"Out of stock",HttpStatus.BAD_REQUEST),
    SHIPPING_ADDRESS_NOT_FOUND(1027,"Shipping address not found",HttpStatus.BAD_REQUEST),
    PAYMENT_NOT_FOUND(1028,"Payment not found",HttpStatus.BAD_REQUEST),
    CART_ITEMS_EMPTY(1029, "Cart items is empty",HttpStatus.BAD_REQUEST),
    PAYMENT_ALREADY_EXISTED(1030,"Payment already existed",HttpStatus.BAD_REQUEST),
    INVALID_PAYMENT_METHOD(1031,"Invalid payment method",HttpStatus.BAD_REQUEST)
    ;

    ErrorCode(int code, String message, HttpStatusCode statusCode) {
        this.code = code;
        this.message = message;
        this.statusCode = statusCode;
    }

    private final int code;
    private final String message;
    private final HttpStatusCode statusCode;
}
