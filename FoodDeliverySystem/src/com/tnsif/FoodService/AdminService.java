package com.tnsif.FoodService;
import java.util.*;
import com.tnsif.FoodModel.*;
public class AdminService {
	Map<Integer, Restaurant> restaurants;
    Map<Integer, DeliveryPerson> deliveryPersons;
    Map<Integer, Order> orders;

    public AdminService(Map<Integer, Restaurant> restaurants,
                        Map<Integer, DeliveryPerson> deliveryPersons,
                        Map<Integer, Order> orders) {
        this.restaurants = restaurants;
        this.deliveryPersons = deliveryPersons;
        this.orders = orders;
    }

    public boolean addRestaurant(int id, String name) {
        if (restaurants.containsKey(id)) return false;
        restaurants.put(id, new Restaurant(id, name));
        return true;
    }

    public boolean addFoodItemToRestaurant(int restaurantId, int foodId, String name, double price) {
        Restaurant r = restaurants.get(restaurantId);
        if (r == null) return false;
        if (r.findFoodItemById(foodId) != null) return false;
        r.addFoodItem(new FoodItem(foodId, name, price));
        return true;
    }

    public void viewRestaurantsAndMenus() {
        for (Restaurant r : restaurants.values()) {
            System.out.println(r);
            for (FoodItem fi : r.getMenu())
                System.out.println("  - " + fi);
        }
    }

    public void addDeliveryPerson(int id, String name, long contactNo) {
        deliveryPersons.put(id, new DeliveryPerson(id, name, contactNo));
    }

    public boolean assignDeliveryPersonToOrder(int orderId, int deliveryPersonId) {
        Order o = orders.get(orderId);
        DeliveryPerson dp = deliveryPersons.get(deliveryPersonId);
        if (o == null || dp == null) return false;
        o.setDeliveryPerson(dp);
        o.setStatus("Assigned");
        return true;
    }

    public void viewOrders() {
        for (Order o : orders.values()) System.out.println(o);
    }
}
