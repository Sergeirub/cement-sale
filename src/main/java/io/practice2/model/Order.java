package io.practice2.model;

import java.time.LocalDateTime;

public class Order {
    private final LocalDateTime orderTime;
    private final String nameOrder;
    private final int quantity;

    public int getQuantity() {
        return quantity;
    }

    public String getNameOrder() {
        return nameOrder;
    }

    public LocalDateTime getOrderTime() {
        return orderTime;
    }

    public Order (LocalDateTime orderTime, String nameOrder, int quantity){
    this.orderTime = orderTime;
    this.nameOrder = nameOrder;
    this.quantity = quantity;

}
}