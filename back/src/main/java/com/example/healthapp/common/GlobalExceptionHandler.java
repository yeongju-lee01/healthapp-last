package com.example.healthapp.common;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.security.access.AccessDeniedException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 🔹 validation 실패 (DTO @Valid 같은 데서 터지는 경우)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse<?> handleValidation(MethodArgumentNotValidException e) {
        String msg = "유효성 검증 실패: " + e.getMessage();
        return ApiResponse.fail(msg);
    }

    // 🔹 서비스에서 던진 일반 비즈니스 오류
    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse<?> handleIllegalState(IllegalStateException e) {
        return ApiResponse.fail(e.getMessage());
    }

    // 🔹 접근 거부 (권한 없음)
    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ApiResponse<?> handleDenied(AccessDeniedException e) {
        return ApiResponse.fail("접근 권한이 없습니다.");
    }

    // 🔹 그 외 예외 (마지막 안전망)
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiResponse<?> handleEtc(Exception e) {
        return ApiResponse.fail("서버 오류가 발생했습니다.");
    }
}
