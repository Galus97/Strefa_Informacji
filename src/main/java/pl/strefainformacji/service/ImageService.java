package pl.strefainformacji.service;

import pl.strefainformacji.dto.request.ImageRequest;
import pl.strefainformacji.dto.response.ImageResponse;

import java.util.List;


public interface ImageService {

    ImageResponse getImage(Long imageId);

    ImageResponse saveImage(ImageRequest imageRequest);

    ImageResponse updateImage(ImageRequest imageRequest);

    void deleteImage(Long imageId);

    List<ImageResponse> getAllImagesByArticle(Long articleId);
}
