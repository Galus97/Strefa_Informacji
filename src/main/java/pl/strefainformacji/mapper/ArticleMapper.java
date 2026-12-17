package pl.strefainformacji.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pl.strefainformacji.conifiguration.MapperConfig;
import pl.strefainformacji.dto.request.ArticleRequest;
import pl.strefainformacji.dto.response.ArticleResponse;
import pl.strefainformacji.model.Article;


@Mapper(config = MapperConfig.class)
public interface ArticleMapper {

    @Mapping(target = "articleId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    Article toArticleModel(ArticleRequest articleRequest);

    ArticleResponse toArticleResponse(Article article);
}
