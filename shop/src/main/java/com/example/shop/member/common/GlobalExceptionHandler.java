package com.example.shop.member.common;


import com.example.shop.member.common.dto.ErrorResponse;
import com.example.shop.member.common.exception.BadRequestException;
import com.example.shop.member.common.exception.NotFoundException;
import org.aspectj.weaver.ast.Not;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {


    //400
    //VALID 해서 에러 뜨는 녀석들의 에러를 이걸로 에러 처리하겠다는 의미
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {

        // 첫 번쨰 에러 메세지를 추출
        String message = ex.getBindingResult().getAllErrors().get(0).getDefaultMessage();
        ErrorResponse errorResponse = new ErrorResponse(message);
        return ResponseEntity.badRequest().body(errorResponse);
    }

    @ExceptionHandler(BadRequestException.class) //  400 사용자 잘못
    public ResponseEntity<ErrorResponse> handleBadRequestException(BadRequestException e) {

        ErrorResponse errorResponse = new ErrorResponse(e.getMessage());
        return ResponseEntity.badRequest().body(errorResponse); // ->401에러와 함께 errorResponse를 제이슨으로 함꼐 보내겠다는 의미가 됩니다.
    }


    //404
    @ExceptionHandler(NotFoundException.class) // 해당 url를 찾을수없다
    public ResponseEntity<ErrorResponse> handlerNotException(NotFoundException e) {
        ErrorResponse errorResponse = new ErrorResponse(e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    @ExceptionHandler(value = Exception.class) //500 서버를 아래로 보내는게 가독성이 좋음 즉 ->서버에러라고 판단은 가장 나중에 판단
    public ResponseEntity<ErrorResponse> handleUnknownException(Exception e) {
        ErrorResponse errorResponse = new ErrorResponse(e.getMessage());
        return ResponseEntity.internalServerError().body(errorResponse); // 500서버에러가 나는거임
    }


}
