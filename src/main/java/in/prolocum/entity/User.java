package in.prolocum.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users", schema = "masters")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String username;

    @Column(length = 255)
    private String password;

    @Column(name = "auth_method", nullable = false, length = 20)
    private String authMethod = "PASSWORD";

    @Column(name = "created_at",
            insertable = false, updatable = false)
    private LocalDateTime createdAt;

    protected User() {
    }

    // Constructor for password-based accounts
    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.authMethod = "PASSWORD";
    }

    // Factory method for OTP-based accounts
    public static User otpAccount(String mobileNumber) {

        User user = new User();

        user.username = mobileNumber;
        user.password = null;
        user.authMethod = "MOBILE_OTP";

        return user;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getAuthMethod() {
        return authMethod;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}