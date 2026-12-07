package platform.modules.auth.service;

import platform.modules.auth.dto.LoginRequest;
import platform.modules.auth.dto.LoginResponse;
import platform.modules.auth.dto.RegisterRequest;
import platform.modules.auth.dto.RegisterResponse;

/**
 * Auth module contract. Controllers depend on this interface only.
 */
public interface AuthService {

    LoginResponse login(LoginRequest request);

    RegisterResponse register(RegisterRequest request);
}