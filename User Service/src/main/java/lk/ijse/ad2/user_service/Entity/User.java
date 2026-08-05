package lk.ijse.ad2.user_service.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false , unique = true)
    private String phoneNumber;

    @Column(nullable = false)
    private String role;

    public User(
            @NotBlank(message = "Full name is required")
            @Size(
                    min = 3,
                    max = 100,
                    message = "Full name must be between 3 and 100 characters"
            )
            String fullName,

            @NotBlank(message = "Email is required")
            @Email(message = "Please enter a valid email address")
            String email,

            @NotBlank(message = "Password is required")
            @Size(
                    min = 6,
                    max = 100,
                    message = "Password must be at least 6 characters"
            )
            String password,

            @NotBlank(message = "Phone number is required")
            @Pattern(
                    regexp = "^(?:\\+94|0)7[0-9]{8}$",
                    message = "Please enter a valid Sri Lankan phone number"
            )
            String phoneNumber,

            @NotBlank(message = "Role is required")
            @Pattern(
                    regexp = "^(ADMIN|USER|STAFF)$",
                    message = "Role must be ADMIN, USER, or STAFF"
            )
            String role
    ) {
        this.name = fullName;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.role = role;
    }

}
