package product.management.electronic.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order{
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;

        @ManyToOne
        @JoinColumn(name = "user_id",nullable = false)
        private user user_id;
        @Column(name = "order_number",nullable = false,unique = true)
        private String order_number;
        @Column(name = "status", nullable = false)
        private String status;
        @Column(name = "total_amount", nullable = false)
        private double total_amount;
        @Column(name = "discount_amount")
        private double discount_amount;
        @Column(name = "payment_method", nullable = false)
        private String payment_method;
        @Column(name = "payment_status",nullable = false)
        private String payment_status;
        @Column(name = "shipping_address", nullable = false)
        private String shipping_address;
        @Column(name = "phone_number", nullable = false)
        private String phoneNumber;
        private String notes;
        private Timestamp created_at;
        private Timestamp updated_at;
}