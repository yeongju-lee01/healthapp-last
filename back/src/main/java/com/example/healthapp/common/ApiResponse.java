package com.example.healthapp.common;

public record ApiResponse<T>(
        boolean success,
        T data,
        String message
) {

    // ✅ 성공 응답 헬퍼
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, data, null);
    }

    // ✅ 실패 응답 헬퍼
    public static <T> ApiResponse<T> fail(String message) {
        return new ApiResponse<>(false, null, message);
    }
}
