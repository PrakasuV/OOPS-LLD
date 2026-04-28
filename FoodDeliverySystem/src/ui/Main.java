package ui;


import model.*;
import service.*;

import java.util.List;
import java.util.Scanner;

public class Main {

    static int rcnt;
    public enum OrderStatus {
        CREATED, PAYMENT_PENDING, CONFIRMED,  PICKED_UP, DELIVERED,
        CANCELLED, REJECTED
    }

    public enum PaymentStatus {
        PENDING, SUCCESS, FAILED, REFUNDED, PARTIAL_REFUNDED
    }
    static RestaurantService restaurantService = new RestaurantService();
    static CartService cartService = new CartService();
    static PricingService pricing = new PricingService();
    static PaymentService payment = new PaymentService();
    static DeliveryService delivery = new DeliveryService();
    static OrderService orderService = new OrderService(pricing, payment, delivery);
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        Restaurant r1 = new Restaurant(1, "FoodHub", "Indian", "Chennai");
        r1.getMenu().add(new MenuItem(1, "Biryani", 150));
        r1.getMenu().add(new MenuItem(2, "Dosa", 60));
        Restaurant r2 = new Restaurant(2, "PizzaWorld", "Italian", "Chennai");
        r2.getMenu().add(new MenuItem(3, "Margherita", 200));
        restaurantService.addr(r1);
        restaurantService.addr(r2);
        delivery.addPartner(new DeliveryPartner(1));
        Customer customer = new Customer(1, "Ram", "Chennai");
        customer.getAddresses().add("Home Address, Chennai");
        List<Restaurant> results = restaurantService.search("Indian", "Chennai");
        System.out.println("\t\t\t Food Delivery System\n" +
                "\t\t\t1.Manage Order\n" +
                "\t\t\t2.Add Restaurant\n" +
                "\t\t\t3.Display Restaurant\n" +
                "\t\t\t4.Exit\n");
        System.out.println("Enter Your Choice: ");
        int choice = sc.nextInt();
        while(true){
            switch(choice){
                case 1:
                    if (results.isEmpty()) {
                        System.out.println("No restaurants found");
                        return;
                    }
                    System.out.println(
                            "\t\t\t1.Start Order\n" +
                            "\t\t\t2.Cancel order\n" +
                            "\t\t\t3.Exit\n");
                    int choices = sc.nextInt();

                    switch (choices){
                        case 1:
                            restaurantService.displayres();
                            System.out.println("Enter restaurant name: ");
                            //System.out.println("Enter restaurant name: ");

                            String s = sc.nextLine();
                            Restaurant selected = results.get(0);
                            //System.out.println("Selected: " + selected.getName());
                            for (MenuItem m : selected.getMenu()) {
                                System.out.println("Menu: " + m.getName() + " ₹" + m.getPrice());
                            }
                            cartService.addToCart(selected.getMenu().get(0));
                            cartService.addToCart(selected.getMenu().get(1));
                            //String promo = sc.nextLine();
                            String address = customer.getAddresses().get(0);
                            Order order = orderService.createOrder(customer, selected,
                                    cartService.getCart(), address, null);

                            if (order == null) return;

                            System.out.println("Subtotal: " + order.getSubtotal() +
                                    ", Tax: " + order.getTax() +
                                    ", Delivery: " + order.getDeliveryFee() +
                                    ", Discount: " + order.getDiscount() +
                                    ", Total: " + order.getTotal() +
                                    " Order id" + order.getId());
                            break;
                        case 2:
                            System.out.println("enter order id");
                            int id = sc.nextInt();
                            orderService.cancelOrder(id);
                            break;
                        case 3:
                            return;
                        default:
                            System.out.println("Invalid choice");
                    }

                    break;
                case 2:
                    System.out.println("Enter restauarnt Details");
                    System.out.println("Enter restaurant name");
                    String name= sc.nextLine();
                    System.out.println("enter restaurant cuisine");
                    String cuisine = sc.nextLine();
                    System.out.println("enter restaurant location");
                    String location = sc.nextLine();
                    restaurantService.add(++rcnt,name,cuisine,location);
                    System.out.println("Restaurant Added Successfully");

                    break;
                case 3:
                    restaurantService.displayres();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }



    }

}
