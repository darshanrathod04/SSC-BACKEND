package platform.modules.auth.exception;

import platform.common.error.BusinessException;
import platform.common.error.ErrorCode;

public class ResourceNotFoundException extends BusinessException {

    public ResourceNotFoundException(String message) {
        super(ErrorCode.RESOURCE_NOT_FOUND, message);
    }
}