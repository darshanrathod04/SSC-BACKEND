package platform.common.error;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import platform.common.api.ApiResponse;
import platform.modules.auth.exception.AuthenticationException;
import platform.modules.auth.exception.ResourceNotFoundException;

/**
 * THE single global exception handler for the whole application.
 *
 * Every error leaves the API in the standard envelope shape with a stable,
 * machine-readable errorCode so both the website and the mobile app can react
 * consistently. The top-level "message" field is part of the contract - do not
 * remove it (the mobile ApiClient parses it).
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<Object>> handleBusinessException(BusinessException ex) {
        return build(ex.getErrorCode(), resolveStatus(ex.getErrorCode()), ex.getMessage());
    }

    /**
     * Maps each ErrorCode family to the HTTP status it deserves, so callers
     * (e.g. wallet "insufficient balance") keep their historical status codes.
     */
    private HttpStatus resolveStatus(ErrorCode code) {
        return switch (code) {
            case VALIDATION_ERROR -> HttpStatus.BAD_REQUEST;
            case UNAUTHORIZED, BAD_CREDENTIALS, TOKEN_EXPIRED -> HttpStatus.UNAUTHORIZED;
            case FORBIDDEN -> HttpStatus.FORBIDDEN;
            case RESOURCE_NOT_FOUND -> HttpStatus.NOT_FOUND;
            case DUPLICATE_RESOURCE -> HttpStatus.CONFLICT;
            case INSUFFICIENT_BALANCE -> HttpStatus.BAD_REQUEST;
            default -> HttpStatus.UNPROCESSABLE_ENTITY;
        };
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiResponse<Object>> handleAuthenticationException(AuthenticationException ex) {
        return build(ErrorCode.BAD_CREDENTIALS, HttpStatus.UNAUTHORIZED, ex.getMessage());
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleResourceNotFoundException(ResourceNotFoundException ex) {
        return build(ErrorCode.RESOURCE_NOT_FOUND, HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationException(MethodArgumentNotValidException ex) {

        Map<String, String> fieldErrors = new HashMap<>();

        ex.getBindingResult().getAllErrors().forEach(error -> {
            String field = ((FieldError) error).getField();
            String message = error.getDefaultMessage();
            fieldErrors.put(field, message);
        });

        ApiResponse<Object> response = ApiResponse.<Object>error(
                "Validation failed",
                fieldErrors,
                ErrorCode.VALIDATION_ERROR.getCode());

        return ResponseEntity.badRequest().body(response);
    }

    /**
     * Catch-all: never leak internal details to clients, but log them server-side.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGeneralException(Exception ex) {
        return build(ErrorCode.INTERNAL_ERROR, HttpStatus.INTERNAL_SERVER_ERROR,
                "An unexpected internal error occurred.");
    }

    private ResponseEntity<ApiResponse<Object>> build(
            ErrorCode errorCode, HttpStatus status, String message) {

        ApiResponse<Object> response =
                ApiResponse.error(message, errorCode.getCode());

        return ResponseEntity.status(status).body(response);
    }
}