package pl.strefainformacji.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pl.strefainformacji.conifiguration.MapperConfig;
import pl.strefainformacji.dto.request.UserDataRequest;
import pl.strefainformacji.dto.response.UserDataResponse;
import pl.strefainformacji.model.User;
import pl.strefainformacji.model.UserData;

@Mapper(config = MapperConfig.class)
public interface UserDataMapper {

    UserDataResponse toUserDataResponse(UserData userData);

    @Mapping(target = "userDataId", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    @Mapping(target = "user", source = "user")
    UserData toUserDataModel(UserDataRequest userDataRequest, User user);
}
