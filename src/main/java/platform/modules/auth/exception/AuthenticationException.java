package platform.modules.auth.exception;

import platform.common.error.BusinessException;
import platform.common.error.ErrorCode;

public class AuthenticationException extends BusinessException {

    public AuthenticationException(String message) {
        super(ErrorCode.BAD_CREDENTIALS, message);
    }
}