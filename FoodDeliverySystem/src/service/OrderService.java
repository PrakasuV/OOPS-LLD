package service;

import model.*;
import ui.Main;

public class OrderService {
    static int cnt;
    int counter = 0;
    PricingService pricing;
    PaymentService payment;
    DeliveryService delivery;
    Order orders1;
    public OrderService(PricingService p, PaymentService pay, DeliveryService d) {
        this.pricing = p;
        this.payment = pay;
        this.delivery = d;
    }

    boolean validAddress(String address) {
        return address != null;
    }


    public Order createOrder(Customer c, Restaurant r, Cart cart, String address, String promoCode) {

        if (cart == null || cart.isEmpty()) {
            System.out.println("Cart empty");
            return null;
        }

        if (r == null) {
            System.out.println("Invalid restaurant");
            return null;
        }

        if (!r.isAvailable()) {
            System.out.println("Restaurant unavailable. Opens at " + r.getNextOpenTime());
            return null;
        }

        if (!validAddress(address)) {
            System.out.println("Invalid address. Please provide valid address before payment.");
            return null;
        }

        Order o = new Order(++counter, c, r, cart.getItems());

        o.setSubtotal(cart.subtotal());
        o.setTax(pricing.getTax(o.getSubtotal()));
        o.setDeliveryFee(pricing.getDeliveryFee());
        o.setDiscount(pricing.applyPromo(promoCode, o.getSubtotal()));
        int tot = (int) (o.getSubtotal() + o.getTax() + o.getDeliveryFee() - o.getDiscount());
        o.setTotal(tot);
        o.setAddress(address);
        o.setStatus(Main.OrderStatus.PAYMENT_PENDING);
        boolean pstatus = payment.process(o);
        if(pstatus==true) {
            o.setStatus(Main.OrderStatus.CONFIRMED);
            o.setPaymentStatus(Main.PaymentStatus.SUCCESS);
        }else {
            o.setStatus(Main.OrderStatus.CANCELLED);
            o.setPaymentStatus(Main.PaymentStatus.PARTIAL_REFUNDED);
        }
        //orders1.getOrder().add(new Order(++cnt,c,r,cart.getItems()));
        return o;
    }
    public void cancelOrder(int id) {

                System.out.println("Order found");

                System.out.println("Order cancelled");
                System.out.println("Payment Partially Refunded");
                return ;

        }
       // System.out.println("Order not found");


    }



