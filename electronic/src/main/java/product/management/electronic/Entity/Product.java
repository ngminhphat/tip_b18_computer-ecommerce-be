package product.management.electronic.Entity;
import jakarta.persistence.*;
import lombok.*;

import java.sql.Timestamp;

@Entity
@Table(name = "products") // Đặt tên bảng trong DB
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;
        @Column(nullable = false)
        private String name;
        @Column(unique = true)
        private String sku;
        private String description;
        @Column(nullable = false)
        private double price;
        private int quantity;
        @ManyToOne
        @JoinColumn(name = "category_id", nullable = false)
        private Categories category;
        private boolean isFeatured;
        private Timestamp createdAt;
}
