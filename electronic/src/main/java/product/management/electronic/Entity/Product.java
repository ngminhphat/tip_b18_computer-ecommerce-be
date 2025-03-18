package product.management.electronic.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Timestamp;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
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

    @Column(nullable = false)
    private String imageUrl;  // Lưu link ảnh từ Cloudinary

    private int quantity;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Categories category;

    private boolean isFeatured;

    private Timestamp createdAt;
}
