package pl.strefainformacji.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;
import pl.strefainformacji.component.Category;
import pl.strefainformacji.component.Tag;
import pl.strefainformacji.conifiguration.MapperConfig;
import pl.strefainformacji.dto.request.ArticleRequest;
import pl.strefainformacji.dto.response.ArticleResponse;
import pl.strefainformacji.model.Article;

import java.util.List;

@Mapper(config = MapperConfig.class)
public interface ArticleMapper {

    @Mapping(target = "articleId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    Article toArticleModel(ArticleRequest articleRequest);

    @Mapping(source = "categories", target = "categories", qualifiedByName = "categoriesToDisplayNames")
    @Mapping(source = "tags", target = "tags", qualifiedByName = "tagsToDisplayNames")
    ArticleResponse toArticleResponse(Article article);

    @Named("categoriesToDisplayNames")
    default List<String> mapCategoriesToDisplayNames(List<Category> categories) {
        if (categories == null) {
            return List.of();
        }
        return categories.stream()
                .map(Category::getDisplayName)
                .toList();
    }

    @Named("tagsToDisplayNames")
    default List<String> mapTagsToDisplayNames(List<Tag> tags) {
        if (tags == null) {
            return List.of();
        }
        return tags.stream()
                .map(Tag::getDisplayName)
                .toList();
    }
}
