package product.management.electronic.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
import java.time.Instant;

@Entity
@Table(name = "users")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class user {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;
        @Column(nullable = false, unique = true)
        private String username;
        @Column(nullable = false, unique = true)
        private String email;
        private String fullname;
        private String password;
        private String role;
        @Column(name = "phone_number")
        private String phone;
        private String address;
        @Column(name = "created_at")
        private Timestamp createdAt;
        @PrePersist
        protected void onCreate() {
                createdAt = Timestamp.from(Instant.now());
        }
}
