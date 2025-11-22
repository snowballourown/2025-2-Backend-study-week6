package com.example.shop.member.common.exception;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String messages) {
        super(messages);
         }
}
