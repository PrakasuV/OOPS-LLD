package service;

import model.DeliveryPartner;
import model.Order;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class DeliveryService {
    List<DeliveryPartner> partners = new ArrayList<>();
    Queue<Order> waitingQueue = new LinkedList<>();

    public void addPartner(DeliveryPartner p) {
        partners.add(p);
    }

    DeliveryPartner assign(Order o) {
        for (DeliveryPartner p : partners) {
            if (p.available) {
                p.available = false;
                o.partner = p;
                System.out.println("Partner " + p.getId() + " assigned");
                return p;
            }
        }
        waitingQueue.offer(o);
        System.out.println("No partner available → order queued");
        return null;
    }


}
