package platform.common.api;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * SCC STANDARD RESPONSE ENVELOPE.
 *
 * Every REST endpoint should eventually wrap its payload in this structure so
 * that the website and the mobile app consume one consistent contract.
 *
 * Shape:
 * {
 *   "success": true/false,
 *   "message": "Human readable message",
 *   "data":    <payload or null>,
 *   "errorCode": "SCC-4xx" (only on failures)
 * }
 *
 * NOTE: the mobile app's ApiClient reads the top-level "message" field on
 * errors - never remove or rename that field.
 */
@JsonInclude(JsonInclude.Include.ALWAYS)
public class ApiResponse<T> {

    private final boolean success;
    private final String message;
    private final T data;
    private final String errorCode;

    private ApiResponse(boolean success, String message, T data, String errorCode) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.errorCode = errorCode;
    }

    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(true, "Success", data, null);
    }

    public static <T> ApiResponse<T> ok(String message, T data) {
        return new ApiResponse<>(true, message, data, null);
    }

    public static ApiResponse<Void> ok(String message) {
        return new ApiResponse<>(true, message, null, null);
    }

    public static <T> ApiResponse<T> error(String message, String errorCode) {
        return new ApiResponse<>(false, message, null, errorCode);
    }

    public static <T> ApiResponse<T> error(String message, T data, String errorCode) {
        return new ApiResponse<>(false, message, data, errorCode);
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }

    public String getErrorCode() {
        return errorCode;
    }
}