package pl.strefainformacji.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pl.strefainformacji.conifiguration.MapperConfig;
import pl.strefainformacji.dto.request.ImageRequest;
import pl.strefainformacji.dto.response.ImageResponse;
import pl.strefainformacji.model.Image;

@Mapper(config = MapperConfig.class, uses = ArticleMapper.class)
public interface ImageMapper {

    @Mapping(source = "article.articleId", target = "articleId")
    ImageResponse toImageResponse(Image image);

    @Mapping(target = "imageId", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    @Mapping(target = "article", source = "articleId", qualifiedByName = "articleById")
    Image toImageModel(ImageRequest imageRequest);
}
