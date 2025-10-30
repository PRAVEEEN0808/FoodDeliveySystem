package com.tnsif.Main;
import java.util.*;
import com.tnsif.FoodModel.*;
import com.tnsif.FoodService.*;
import com.tnsif.Util.*;
public class OnlineFoodDeliverySystem {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        Map<Integer, Restaurant> restaurants = new LinkedHashMap<>();
	        Map<Integer, DeliveryPerson> deliveryPersons = new LinkedHashMap<>();
	        Map<Integer, Customer> customers = new LinkedHashMap<>();
	        Map<Integer, Order> orders = new LinkedHashMap<>();

	        AdminService adminService = new AdminService(restaurants, deliveryPersons, orders);
	        CustomerService customerService = new CustomerService(customers, restaurants, orders, 1);

	        boolean running = true;
	        while (running) {
	            System.out.println("\n1. Admin Menu\n2. Customer Menu\n3. Exit");
	            System.out.print("Choose an option: ");
	            int mainChoice = InputHelper.safeNextInt(sc);

	            switch (mainChoice) {
	                case 1 -> runAdminMenu(sc, adminService);
	                case 2 -> runCustomerMenu(sc, customerService);
	                case 3 -> {
	                    System.out.println("Exiting... Goodbye!");
	                    running = false;
	                }
	                default -> System.out.println("Invalid option.");
	            }
	        }
	        sc.close();
	    }

	    private static void runAdminMenu(Scanner sc, AdminService adminService) {
	        boolean adminRunning = true;
	        while (adminRunning) {
	            System.out.println("\n--- Admin Menu ---");
	            System.out.println("1. Add Restaurant");
	            System.out.println("2. Add Food Item to Restaurant");
	            System.out.println("3. View Restaurants and Menus");
	            System.out.println("4. View Orders");
	            System.out.println("5. Add Delivery Person");
	            System.out.println("6. Assign Delivery Person to Order");
	            System.out.println("7. Exit");
	            System.out.print("Choose an option: ");

	            int choice = InputHelper.safeNextInt(sc);
	            switch (choice) {
	                case 1 -> {
	                    System.out.print("Enter Restaurant ID: ");
	                    int rid = InputHelper.safeNextInt(sc);
	                    System.out.print("Enter Restaurant Name: ");
	                    String rname = InputHelper.safeNextLine(sc);
	                    adminService.addRestaurant(rid, rname);
	                }
	                case 2 -> {
	                    System.out.print("Enter Restaurant ID: ");
	                    int rId = InputHelper.safeNextInt(sc);
	                    System.out.print("Enter Food Item ID: ");
	                    int fid = InputHelper.safeNextInt(sc);
	                    System.out.print("Enter Food Item Name: ");
	                    String fname = InputHelper.safeNextLine(sc);
	                    System.out.print("Enter Price: ");
	                    double price = InputHelper.safeNextDouble(sc);
	                    adminService.addFoodItemToRestaurant(rId, fid, fname, price);
	                }
	                case 3 -> adminService.viewRestaurantsAndMenus();
	                case 4 -> adminService.viewOrders();
	                case 5 -> {
	                    System.out.print("Enter Delivery Person ID: ");
	                    int id = InputHelper.safeNextInt(sc);
	                    System.out.print("Enter Name: ");
	                    String name = InputHelper.safeNextLine(sc);
	                    System.out.print("Enter Contact: ");
	                    long contact = InputHelper.safeNextLong(sc);
	                    adminService.addDeliveryPerson(id, name, contact);
	                }
	                case 6 -> {
	                    System.out.print("Enter Order ID: ");
	                    int oid = InputHelper.safeNextInt(sc);
	                    System.out.print("Enter Delivery Person ID: ");
	                    int did = InputHelper.safeNextInt(sc);
	                    adminService.assignDeliveryPersonToOrder(oid, did);
	                }
	                case 7 -> adminRunning = false;
	                default -> System.out.println("Invalid choice.");
	            }
	        }
	    }

	    private static void runCustomerMenu(Scanner sc, CustomerService customerService) {
	        boolean custRunning = true;
	        while (custRunning) {
	            System.out.println("\n--- Customer Menu ---");
	            System.out.println("1. Add Customer");
	            System.out.println("2. Add Food to Cart");
	            System.out.println("3. View Cart");
	            System.out.println("4. Place Order");
	            System.out.println("5. View Orders");
	            System.out.println("6. Exit");
	            System.out.print("Choose an option: ");

	            int choice = InputHelper.safeNextInt(sc);
	            switch (choice) {
	                case 1 -> {
	                    System.out.print("Enter ID: ");
	                    int id = InputHelper.safeNextInt(sc);
	                    System.out.print("Enter Name: ");
	                    String name = InputHelper.safeNextLine(sc);
	                    System.out.print("Enter Contact: ");
	                    long contact = InputHelper.safeNextLong(sc);
	                    customerService.addCustomer(id, name, contact);
	                }
	                case 2 -> {
	                    System.out.print("Enter Customer ID: ");
	                    int cid = InputHelper.safeNextInt(sc);
	                    System.out.print("Enter Restaurant ID: ");
	                    int rid = InputHelper.safeNextInt(sc);
	                    System.out.print("Enter Food Item ID: ");
	                    int fid = InputHelper.safeNextInt(sc);
	                    System.out.print("Enter Quantity: ");
	                    int qty = InputHelper.safeNextInt(sc);
	                    customerService.addFoodToCart(cid, rid, fid, qty);
	                }
	                case 3 -> {
	                    System.out.print("Enter Customer ID: ");
	                    int cid = InputHelper.safeNextInt(sc);
	                    customerService.viewCart(cid);
	                }
	                case 4 -> {
	                    System.out.print("Enter Customer ID: ");
	                    int cid = InputHelper.safeNextInt(sc);
	                    System.out.print("Enter Delivery Address: ");
	                    String addr = InputHelper.safeNextLine(sc);
	                    int orderId = customerService.placeOrder(cid, addr);
	                    if (orderId > 0) System.out.println("Order placed! ID: " + orderId);
	                }
	                case 5 -> {
	                    System.out.print("Enter Customer ID: ");
	                    int cid = InputHelper.safeNextInt(sc);
	                    customerService.viewOrdersForCustomer(cid);
	                }
	                case 6 -> custRunning = false;
	                default -> System.out.println("Invalid choice.");
	            }
	        }
}
}
