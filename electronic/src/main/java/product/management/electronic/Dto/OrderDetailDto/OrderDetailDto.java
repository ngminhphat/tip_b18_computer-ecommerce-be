package product.management.electronic.Dto.OrderDetailDto;

import java.sql.Timestamp;

public class OrderDetailDto {
    private int id;
    private String orderName;
    private String productName;
    private int quantity;
    private int unit_price;
    private double subtotal;
    private Timestamp createdAt;
    public OrderDetailDto(){}
    public OrderDetailDto(int id, String orderName, String productName, int quantity, int unitPrice, double subtotal, Timestamp createdAt) {
        this.id = id;
        this.orderName = orderName;
        this.productName = productName;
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

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getOrderName() {
        return orderName;
    }

    public void setOrderName(String orderName) {
        this.orderName = orderName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
