package model;

public class DeliveryPartner {
    int id;
    public boolean available = true;

    public DeliveryPartner(int id) { this.id = id; }

    public int getId() {
        return id;
    }

    public boolean isAvailable() {
        return available;
    }
}

