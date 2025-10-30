package com.tnsif.FoodService;
import java.util.*;
import com.tnsif.FoodModel.*;
public class CustomerService {
	Map<Integer, Customer> customers;
    Map<Integer, Restaurant> restaurants;
    Map<Integer, Order> orders;
    private int nextOrderId;

    public CustomerService(Map<Integer, Customer> customers,
                           Map<Integer, Restaurant> restaurants,
                           Map<Integer, Order> orders,
                           int initialOrderId) {
        this.customers = customers;
        this.restaurants = restaurants;
        this.orders = orders;
        this.nextOrderId = initialOrderId;
    }

    public boolean addCustomer(int id, String username, long contactNo) {
        if (customers.containsKey(id)) return false;
        customers.put(id, new Customer(id, username, contactNo));
        return true;
    }

    public boolean addFoodToCart(int customerId, int restaurantId, int foodItemId, int quantity) {
        Customer c = customers.get(customerId);
        Restaurant r = restaurants.get(restaurantId);
        if (c == null || r == null) return false;
        FoodItem fi = r.findFoodItemById(foodItemId);
        if (fi == null) return false;
        c.getCart().addItem(fi, quantity);
        return true;
    }

    public int placeOrder(int customerId, String deliveryAddress) {
        Customer c = customers.get(customerId);
        if (c == null) return -1;
        if (c.getCart().getItems().isEmpty()) return -2;

        Order o = new Order(nextOrderId++, c);
        for (Map.Entry<FoodItem, Integer> e : c.getCart().getItems().entrySet())
            o.addItem(e.getKey(), e.getValue());
        o.setDeliveryAddress(deliveryAddress);
        orders.put(o.getOrderId(), o);
        c.getCart().clear();
        return o.getOrderId();
    }

    public void viewCart(int customerId) {
        Customer c = customers.get(customerId);
        if (c == null) return;
        System.out.println(c.getCart());
    }

    public void viewOrdersForCustomer(int customerId) {
        for (Order o : orders.values()) {
            if (o.getCustomer().getUserId() == customerId)
                System.out.println(o);
        }
    }
}
