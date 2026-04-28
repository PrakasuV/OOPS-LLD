package model;
import ui.Main;

import java.util.*;
public class Order {
    public int id;
    Customer customer;
    Restaurant restaurant;
    List<MenuItem> items;
    double subtotal;
    double tax;
    double deliveryFee;
    double discount;
    double total;
    String address;
    Main.OrderStatus status = Main.OrderStatus.CREATED;
    Main.PaymentStatus paymentStatus = Main.PaymentStatus.PENDING;
    public DeliveryPartner partner;
    boolean prepared = false;
    List<Order> order = new ArrayList<Order>();
    public Order(int id, Customer c, Restaurant r, List<MenuItem> items) {
        this.id = id;
        this.customer = c;
        this.restaurant = r;
        this.items = new ArrayList<>(items);
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getTax() {
        return tax;
    }

    public double getDeliveryFee() {
        return deliveryFee;
    }

    public double getDiscount() {
        return discount;
    }

    public double getTotal() {
        return total;
    }

    public String getAddress() {
        return address;
    }

    public Main.OrderStatus getStatus() {
        return status;
    }

    public Main.PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public DeliveryPartner getPartner() {
        return partner;
    }

    public boolean isPrepared() {
        return prepared;
    }

    public List<Order> getOrder() {
        return order;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public void setItems(List<MenuItem> items) {
        this.items = items;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public void setDeliveryFee(double deliveryFee) {
        this.deliveryFee = deliveryFee;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setStatus(Main.OrderStatus status) {
        this.status = status;
    }

    public void setPaymentStatus(Main.PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public void setPartner(DeliveryPartner partner) {
        this.partner = partner;
    }

    public void setPrepared(boolean prepared) {
        this.prepared = prepared;
    }
}
