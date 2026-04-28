package model;

import java.util.*;
public class Restaurant {
    int id;
    String name;
    String cuisine;
    String location;
    boolean isAvailable = true;
    String nextOpenTime = "18:00";
    List<MenuItem> menu = new ArrayList<>();

    public Restaurant(int id, String name, String cuisine, String location) {
        this.id = id;
        this.name = name;
        this.cuisine = cuisine;
        this.location = location;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCuisine() {
        return cuisine;
    }

    public String getLocation() {
        return location;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getNextOpenTime() {
        return nextOpenTime;
    }

    public List<MenuItem> getMenu() {
        return menu;
    }
}

