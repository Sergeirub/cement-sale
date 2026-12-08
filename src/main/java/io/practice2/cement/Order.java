package io.practice2.cement;

import java.time.LocalDateTime;

public class Order {
   private LocalDateTime orderTime;
   private String nameOrder;
   private int quantity;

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