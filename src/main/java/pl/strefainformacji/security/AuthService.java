package pl.strefainformacji.security;

import pl.strefainformacji.dto.request.UserLoginRequest;
import pl.strefainformacji.dto.request.UserRegisterRequest;
import pl.strefainformacji.dto.response.UserLoginResponse;
import pl.strefainformacji.dto.response.UserResponse;
import pl.strefainformacji.exception.ValidationException;


public interface AuthService {

    UserLoginResponse authenticate (UserLoginRequest request);

    UserResponse saveNewUser(UserRegisterRequest userRequest) throws ValidationException;
}
