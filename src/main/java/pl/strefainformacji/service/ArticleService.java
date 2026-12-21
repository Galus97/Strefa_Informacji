package pl.strefainformacji.service;

import org.springframework.data.domain.Pageable;
import pl.strefainformacji.component.Category;
import pl.strefainformacji.component.Tag;
import pl.strefainformacji.dto.request.ArticleRequest;
import pl.strefainformacji.dto.response.ArticleResponse;
import pl.strefainformacji.dto.search_param.ArticleSearchParameters;
import pl.strefainformacji.model.Article;

import java.util.List;

public interface ArticleService {

    ArticleResponse getArticleResponse(Long articleId);

    ArticleResponse saveArticle(ArticleRequest articleRequest);

    void deleteArticle(Long articleId);

    ArticleResponse updateArticle(ArticleRequest articleRequest);

    List<ArticleResponse> getAllArticles(Pageable pageable);

    List<ArticleResponse> getArticlesByCategory(List<Category> categories, Pageable pageable);

    List<ArticleResponse> getArticleByTags(List<Tag> tags);

    List<ArticleResponse> getArticlesCreatedAtBetween(String from, String to, Pageable pageable);

    ArticleResponse getArticleByTitle(String title);

    List<ArticleResponse> search(ArticleSearchParameters articleSearchParameters);

    Article getArticleOrThrow(Long articleId);
}
