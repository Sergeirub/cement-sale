package io.practice2.cement;

import java.util.*;

public class CementSaleCalculator {
    private double pricePerKg;
    private int initialDiscount;
    private int discountStep;
    public CementSaleCalculator(double pricePerKg, int initialDiscount, int discountStep) {
        this.pricePerKg = pricePerKg;
        this.initialDiscount = initialDiscount;
        this.discountStep = discountStep;
    }
    public Map<String, Double> calculate(List<Order> orders){
        List<Order> sortedOrders = new ArrayList<>(orders);
        sortedOrders.sort(Comparator.comparing(Order::getOrderTime));
        Map<String, Double> totals = new HashMap<>();
        for (int i = 0; i < sortedOrders.size(); i++) {
            int discount = Math.max(0, initialDiscount - (discountStep * i));
            Order order = sortedOrders.get(i);
            int quantity = order.getQuantity();
            String companyName = order.getNameOrder();
            double discountMultiplier = 1 - discount / 100.0;
            double orderCost = pricePerKg * quantity * discountMultiplier;
            double currentTotal = totals.getOrDefault(companyName, 0.0);
            totals.put(companyName, currentTotal + orderCost);
        }
        return totals;
    }
}
