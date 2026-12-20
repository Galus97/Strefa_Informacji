package pl.strefainformacji.service;

import pl.strefainformacji.dto.request.UserRequest;
import pl.strefainformacji.dto.response.UserResponse;
import pl.strefainformacji.model.User;


public interface UserService {

    UserResponse getUserResponse(User user);

    void deleteUser(User user);

    UserResponse updateUser(UserRequest userRequest, User user);

    User getUserOrThrowIfNotExist(Long id);
}
