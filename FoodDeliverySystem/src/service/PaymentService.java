package service;

import model.Order;
import ui.Main;

public class PaymentService {
    boolean process(Order order) {

        boolean success = true; // 80% success
        if (success) {
            order.setPaymentStatus(Main.PaymentStatus.SUCCESS);
            return true;
        } else {
            order.setPaymentStatus(Main.PaymentStatus.FAILED);
            return false;
        }
    }
}