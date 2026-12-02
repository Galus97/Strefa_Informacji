package pl.strefainformacji.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Data
@Builder
@SQLDelete(sql = "UPDATE images SET is_deleted = true WHERE image_id=?")
@SQLRestriction("is_deleted=false")
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "images")
public class Image {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    @Column(name = "image_id")
    private Long imageId;

    @NotBlank
    @Column(name = "src_img")
    private String srcImg;

    @NotBlank
    @Column(name = "alt_img")
    private String altImg;

    @ManyToOne
    @JoinColumn(name = "article_id", nullable = false)
    private Article article;

    @Column(nullable = false, name = "is_deleted")
    private boolean isDeleted = false;
}
