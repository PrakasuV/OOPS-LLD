package model;

import java.util.ArrayList;
import java.util.*;

public class Customer extends User {
    //int id;
    //String name;
    private List<String> addresses = new ArrayList<>();
    private String currentLocation;

    public Customer(int id, String name, String location) {
        this.id = id;
        this.name = name;
        this.currentLocation = location;

    }

    public List<String> getAddresses() {
        return addresses;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }
}