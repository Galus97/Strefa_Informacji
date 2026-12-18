package pl.strefainformacji.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pl.strefainformacji.conifiguration.MapperConfig;
import pl.strefainformacji.dto.request.ImageRequest;
import pl.strefainformacji.dto.response.ImageResponse;
import pl.strefainformacji.model.Image;

@Mapper(config = MapperConfig.class)
public interface ImageMapper {
    @Mapping(target = "imageId", ignore = true)
    ImageResponse toImageResponse(Image image);

    Image toImageModel(ImageRequest imageRequest);
}
