package product.management.electronic.Entity;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name ="orderdetail")
public class OrderDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;
    @ManyToOne
    @JoinColumn(name = "order_id",nullable = false)
    private Order order;
    @ManyToOne
    @JoinColumn(name = "product_id",nullable = false)
    private Product product;
    @Column(name = "quantity", nullable = false)
    private int quantity;
    @Column(name = "unit_price",nullable = false)
    private int unit_price;
    @Column(name = "sub_total", nullable = false)
    //subtotal = quantity * unit_price
    private double subtotal;
    private Timestamp createdAt;
    public OrderDetail(){}
    public OrderDetail(int id, Order order, Product product, int quantity, int unitPrice, double subtotal, Timestamp createdAt) {
        Id = id;
        this.order = order;
        this.product = product;
        this.quantity = quantity;
        unit_price = unitPrice;
        this.subtotal = subtotal;
        this.createdAt = createdAt;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public int getUnit_price() {
        return unit_price;
    }

    public void setUnit_price(int unit_price) {
        this.unit_price = unit_price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }
}
