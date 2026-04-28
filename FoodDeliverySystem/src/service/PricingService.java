package service;

public class PricingService {
    double taxrate = 0.1;
    double deliveryfee = 30;

    double getTax(double subtotal) {
        return subtotal * taxrate;
    }
    double getDeliveryFee() {
        return deliveryfee;
    }

    double applyPromo(String code, double subtotal) {
        if (code == null || code.isEmpty()) return 0;
        if ("SAVE20".equalsIgnoreCase(code)) return Math.min(20, subtotal * 0.2);
        if ("FLAT50".equalsIgnoreCase(code)) return Math.min(50, subtotal * 0.5);
        return 0;
    }
}

