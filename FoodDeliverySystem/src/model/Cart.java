package model;
import java.util.*;
public class Cart {
    List<MenuItem> items = new ArrayList<>();
    public void add(MenuItem item) { items.add(item); }
    public boolean isEmpty() { return items.isEmpty(); }
    public double subtotal() {
        double s = 0;
        for (MenuItem m : items) s += m.price;
        return s;
    }
    void clear() { items.clear(); }

    public List<MenuItem> getItems() {
        return items;
    }

}
