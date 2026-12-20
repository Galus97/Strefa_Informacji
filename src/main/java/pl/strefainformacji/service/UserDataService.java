package pl.strefainformacji.service;

import pl.strefainformacji.dto.request.UserDataRequest;
import pl.strefainformacji.dto.response.UserDataResponse;
import pl.strefainformacji.model.User;

public interface UserDataService {

    UserDataResponse getUserDataByUser(User user);

    UserDataResponse saveUserData(UserDataRequest userDataRequest, User user);

    UserDataResponse updateUserData(UserDataRequest userDataRequest, User user);

    void deleteUserData (User user);
}