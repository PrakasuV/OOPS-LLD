package service;

import model.Restaurant;

import java.util.ArrayList;
import java.util.List;

public class RestaurantService {
    List<Restaurant> restaurants = new ArrayList<>();


    public List<Restaurant> search(String cuisine, String location) {
        List<Restaurant> res = new ArrayList<>();
        for (Restaurant r : restaurants) {
            if ((cuisine == null || r.getCuisine().equalsIgnoreCase(cuisine)) &&
                    (location == null || r.getLocation().equalsIgnoreCase(location))) {
                res.add(r);
            }
        }
        return res;
    }

    public void add(int i, String name, String cuisine, String location) {
        restaurants.add(new Restaurant(i,name,cuisine,location));
    }

    public void displayres(){
        for(Restaurant r : restaurants){
            System.out.println(r.getName());
        }
    }
    public void addr(Restaurant r){
        restaurants.add(r);
    }
}
