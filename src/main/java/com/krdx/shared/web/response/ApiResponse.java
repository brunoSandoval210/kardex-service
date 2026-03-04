package com.krdx.shared.web.response;

import java.time.LocalDateTime;
import java.util.List;

public record ApiResponse<T>(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path,
        T data) {
    public static <T> ApiResponse<T> success(T data, String message, String path, int status) {
        return new ApiResponse<>(LocalDateTime.now(), status, null, message, path, data);
    }

    public static <T> ApiResponse<T> error(String error, String message, String path, int status) {
        return new ApiResponse<>(LocalDateTime.now(), status, error, message, path, null);
    }


    public static <T> ApiResponse<List<T>> successList(List<T> data, String message, String path, int status) {
        return new ApiResponse<>(LocalDateTime.now(), status, null, message, path, data);
    }
}
