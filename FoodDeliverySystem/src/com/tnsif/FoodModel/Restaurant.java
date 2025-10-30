package com.tnsif.FoodModel;
import java.util.*;
public class Restaurant {
	private int id;
    private String name;
    private List<FoodItem> menu = new ArrayList<>();

    public Restaurant(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public List<FoodItem> getMenu() { return menu; }

    public void addFoodItem(FoodItem item) { menu.add(item); }

    public boolean removeFoodItemById(int foodItemId) {
        return menu.removeIf(fi -> fi.getId() == foodItemId);
    }

    public FoodItem findFoodItemById(int foodItemId) {
        for (FoodItem fi : menu) if (fi.getId() == foodItemId) return fi;
        return null;
    }

    @Override
    public String toString() {
        return String.format("Restaurant ID: %d, Name: %s", id, name);
    }
}
