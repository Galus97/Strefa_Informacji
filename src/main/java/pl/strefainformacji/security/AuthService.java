package pl.strefainformacji.security;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.strefainformacji.component.ErrorMessages;
import pl.strefainformacji.dto.request.UserLoginRequest;
import pl.strefainformacji.dto.request.UserRegisterRequest;
import pl.strefainformacji.dto.response.UserLoginResponse;
import pl.strefainformacji.dto.response.UserResponse;
import pl.strefainformacji.exception.ValidationException;
import pl.strefainformacji.mapper.UserMapper;
import pl.strefainformacji.model.User;
import pl.strefainformacji.repository.UserRepository;
import pl.strefainformacji.util.RegisterValidator;
import pl.strefainformacji.util.ServiceValidator;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final ServiceValidator serviceValidator;
    private final PasswordEncoder passwordEncoder;
    private final RegisterValidator registerValidator;
    private final UserRepository userRepository;

    public UserLoginResponse authenticate (UserLoginRequest request) {
        Optional<User> user = userRepository.findByEmail(request.getEmail());
        if (user.isEmpty()) {
            throw new RuntimeException("user.isEmpty()");
        }

        String passwordFromDb = user.get().getPassword();
        if (!passwordEncoder.matches(request.getPassword(), passwordFromDb)) {
            throw new RuntimeException("passwordEncoder.matches(request.getPassword(), passwordFromDb)");
        }

        Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                request.getEmail(), request.getPassword()));
        String token = jwtUtil.generateToken(authenticate.getName());
        return new UserLoginResponse(token);
    }

    @Transactional
    public UserResponse saveNewUser(UserRegisterRequest userRequest) throws ValidationException {
        serviceValidator.throwIfRequestIsNull(userRequest, ErrorMessages.USER_REQUEST_IS_NULL);

        List<String> validationFailures = registerValidator.validateErrors(userRequest);

        if (validationFailures.isEmpty()) {
            User user = UserMapper.toUserModel(userRequest);
            user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
            return UserMapper.toUserResponse(userRepository.save(user));
        } else  {
            throw new ValidationException(validationFailures);
        }

    }
}
