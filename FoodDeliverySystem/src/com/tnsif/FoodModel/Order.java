package com.tnsif.FoodModel;
import java.util.*;
public class Order {
	private int orderId;
    private Customer customer;
    private Map<FoodItem, Integer> items = new LinkedHashMap<>();
    private String status = "Pending";
    private DeliveryPerson deliveryPerson = null;
    private String deliveryAddress = "";

    public Order(int orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
    }

    public int getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public void setDeliveryAddress(String addr) { this.deliveryAddress = addr; }
    public void setStatus(String s) { this.status = s; }
    public void setDeliveryPerson(DeliveryPerson dp) { this.deliveryPerson = dp; }

    public void addItem(FoodItem food, int qty) {
        if (qty <= 0) return;
        items.put(food, items.getOrDefault(food, 0) + qty);
    }

    public double getTotalCost() {
        double total = 0;
        for (Map.Entry<FoodItem, Integer> e : items.entrySet())
            total += e.getKey().getPrice() * e.getValue();
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order{orderId=").append(orderId)
          .append(", customer=").append(customer.getUsername())
          .append(", status='").append(status).append("', total=Rs. ")
          .append(String.format("%.2f", getTotalCost())).append("}");
        return sb.toString();
    }
}
