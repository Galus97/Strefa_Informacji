package pl.strefainformacji.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;
import pl.strefainformacji.conifiguration.MapperConfig;
import pl.strefainformacji.dto.request.UserRegisterRequest;
import pl.strefainformacji.dto.request.UserRequest;
import pl.strefainformacji.dto.response.UserResponse;
import pl.strefainformacji.model.User;

import java.util.Optional;

@Mapper(config = MapperConfig.class)
public interface UserMapper {

    @Mapping(target = "userId", source = "user.userId")
    UserResponse toUserResponse(User user);

    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    User toUserModel(UserRegisterRequest userRequest);

    @Named("userById")
    default User userById(Long id) {
        return Optional.ofNullable(id)
                .map(User::new)
                .orElse(null);
    }
}
