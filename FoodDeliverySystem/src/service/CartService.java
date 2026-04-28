package service;
import model.Cart;
import model.MenuItem;

import java.util.*;
public class CartService {
    Cart cart = new Cart();

    public void addToCart(MenuItem item) {
        if (item == null || !item.isAvailable()) {
            System.out.println("Item unavailable");
            return;
        }
        cart.add(item);
        System.out.println(item.getName() + " added to cart");
    }

    public Cart getCart() { return cart; }
}

