package pl.strefainformacji.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.validator.constraints.Length;

@Entity
@Data
@Builder
@SQLDelete(sql = "UPDATE users SET is_deleted = true WHERE user_id=?")
@SQLRestriction("is_deleted=false")
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @Length(min = 3)
    @Column(name = "first_name")
    private String firstName;

    @Length(min = 3)
    @Column(name = "last_name")
    private String lastName;

    @Length(min = 5)
    @Column(unique = true)
    @Email
    private String email;

    @Length(min = 5)
    private String password;

    @Column(name = "is_subscriber")
    private boolean isSubscriber;

    @Column(nullable = false, name = "is_deleted")
    private boolean isDeleted = false;

    public User(Long userId) {
        this.userId = userId;
    }
}
