package com.tnsif.FoodModel;
import java.util.*;
public class Cart {
	  private Map<FoodItem, Integer> items = new LinkedHashMap<>();

	    public void addItem(FoodItem foodItem, int quantity) {
	        if (quantity <= 0) return;
	        items.put(foodItem, items.getOrDefault(foodItem, 0) + quantity);
	    }

	    public void removeItem(FoodItem foodItem) {
	        items.remove(foodItem);
	    }

	    public Map<FoodItem, Integer> getItems() {
	        return Collections.unmodifiableMap(items);
	    }

	    public double getTotalCost() {
	        double total = 0;
	        for (Map.Entry<FoodItem, Integer> e : items.entrySet()) {
	            total += e.getKey().getPrice() * e.getValue();
	        }
	        return total;
	    }

	    public void clear() {
	        items.clear();
	    }

	    @Override
	    public String toString() {
	        if (items.isEmpty()) return "Cart is empty.";
	        StringBuilder sb = new StringBuilder();
	        for (Map.Entry<FoodItem, Integer> e : items.entrySet()) {
	            FoodItem f = e.getKey();
	            int q = e.getValue();
	            sb.append(String.format("Food Item: %s, Quantity: %d, Cost: Rs. %.2f\n",
	                    f.getName(), q, f.getPrice() * q));
	        }
	        sb.append(String.format("Total Cost: Rs. %.2f", getTotalCost()));
	        return sb.toString();
	    }
}
