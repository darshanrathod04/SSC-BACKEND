package platform.common.error;

/**
 * Machine-readable error codes shared across all SCC clients.
 * Prefix convention: SCC-<http status>-<sequence>
 */
public enum ErrorCode {

    VALIDATION_ERROR("SCC-400-001"),
    UNAUTHORIZED("SCC-401-001"),
    BAD_CREDENTIALS("SCC-401-002"),
    TOKEN_EXPIRED("SCC-401-003"),
    FORBIDDEN("SCC-403-001"),
    RESOURCE_NOT_FOUND("SCC-404-001"),
    DUPLICATE_RESOURCE("SCC-409-001"),
    BUSINESS_RULE_VIOLATION("SCC-422-001"),
    INSUFFICIENT_BALANCE("SCC-422-002"),
    INTERNAL_ERROR("SCC-500-001");

    private final String code;

    ErrorCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}