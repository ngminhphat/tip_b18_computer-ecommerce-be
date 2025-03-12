package product.management.electronic.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.sql.Timestamp;

@Entity
@Table(name = "categories") // Định nghĩa tên bảng
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Categories {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;
        @Column(nullable = false)
        private String name;
        private String description;
        @Column(nullable = false)
        private String type;
        @Column(nullable = false, updatable = false)
        private Timestamp createdAt;
}
