package product.management.electronic.Dto.OrderDto;

import java.sql.Timestamp;

public class OrderDto {
    private int id;
    private String userName;
    private String orderNumber;
    private String status;
    private double total_amount;
    private String payment_method;
    private String payment_status;
    private String shipping_address;
    private String phoneNumber;
    private String notes;
    private Timestamp created_at;
    private Timestamp updated_at;
    public OrderDto(){}
    public OrderDto(int id, String userName, String orderNumber, String status, double totalAmount, String paymentMethod, String paymentStatus, String shippingAddress, String phoneNumber, String notes, Timestamp createdAt, Timestamp updatedAt) {
        this.id = id;
        this.userName = userName;
        this.orderNumber = orderNumber;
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

    public void setUpdated_at(Timestamp updated_at) {
        this.updated_at = updated_at;
    }

    public Timestamp getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Timestamp created_at) {
        this.created_at = created_at;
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

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
