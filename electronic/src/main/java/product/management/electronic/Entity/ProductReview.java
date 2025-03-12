package product.management.electronic.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
@Entity
@Table(name = "review")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductReview{
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;
        private String comment;
        @Min(1) @Max(5)
        private int rating;
        private Timestamp createdAt;
        @ManyToOne
        @JoinColumn(name = "user_id",nullable = false)
        private user userId;
        @ManyToOne
        @JoinColumn(name = "product_id",nullable = false)
        private Product productId;
}
