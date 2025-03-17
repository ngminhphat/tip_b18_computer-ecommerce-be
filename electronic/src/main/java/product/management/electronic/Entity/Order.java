package product.management.electronic.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;
import java.time.Instant;

@Entity
@Table(name = "orders")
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

    public Order(int id, user userId, String orderNumber, String status, double totalAmount, String paymentMethod, String paymentStatus, String shippingAddress, String phoneNumber, String notes, Timestamp createdAt, Timestamp updatedAt) {
        this.id = id;
        user_id = userId;
        order_number = orderNumber;
        this.status = status;
        total_amount = totalAmount;
        payment_method = paymentMethod;
        payment_status = paymentStatus;
        shipping_address = shippingAddress;
        this.phoneNumber = phoneNumber;
        this.notes = notes;
        created_at = createdAt;
        updated_at = updatedAt;
    }

    public Timestamp getUpdated_at() {
        return updated_at;
    }

    @PreUpdate
    protected void onUpdate(){
        updated_at = Timestamp.from(Instant.now());
    }

    public Timestamp getCreated_at() {
        return created_at;
    }

    @PrePersist
    protected void onCreate(){
        Timestamp timestamp = Timestamp.from(Instant.now());
        created_at = timestamp;
        updated_at = timestamp;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getShipping_address() {
        return shipping_address;
    }

    public void setShipping_address(String shipping_address) {
        this.shipping_address = shipping_address;
    }

    public String getPayment_status() {
        return payment_status;
    }

    public void setPayment_status(String payment_status) {
        this.payment_status = payment_status;
    }

    public String getPayment_method() {
        return payment_method;
    }

    public void setPayment_method(String payment_method) {
        this.payment_method = payment_method;
    }

    public double getTotal_amount() {
        return total_amount;
    }

    public void setTotal_amount(double total_amount) {
        this.total_amount = total_amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getOrder_number() {
        return order_number;
    }

    public void setOrder_number(String order_number) {
        this.order_number = order_number;
    }

    public String getUser_id() {
        return user_id != null? user_id.getUsername() : null;
    }

    public void setUser_id(user user_id) {
        this.user_id = user_id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}