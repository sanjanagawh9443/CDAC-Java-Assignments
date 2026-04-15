

package JavaAssignment;

import java.util.*;

// --- Step 1: Model Logic ---
class CartProduct {
    private int id;
    private String name;
    private double price;
    private int qty;

    public CartProduct(int id, String name, double price, int qty) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.qty = qty;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }

    @Override
    public String toString() {
        return id + ". " + name + " | Price: " + price + "/- | Stock: " + qty;
    }
}

// --- Step 2 & 3: Service and Test Logic ---
public class UserCartSystem {
    // List of available products (Existing products for sell)
    static List<CartProduct> inventory = new ArrayList<>();
    
    // User Cart: Username (Key) and List of Products (Value)
    static Map<String, List<CartProduct>> userCarts = new HashMap<>();
    
    static Scanner sc = new Scanner(System.in);

    // <Hint: Use static block add 10 products use hardcoded values>
    static {
        inventory.add(new CartProduct(1, "Shoes", 3000, 10));
        inventory.add(new CartProduct(2, "Shirts", 1500, 20));
        inventory.add(new CartProduct(3, "Bags", 2000, 15));
        inventory.add(new CartProduct(4, "Watch", 5000, 5));
        inventory.add(new CartProduct(5, "Jeans", 1200, 25));
        inventory.add(new CartProduct(6, "Cap", 500, 50));
        inventory.add(new CartProduct(7, "Belt", 800, 30));
        inventory.add(new CartProduct(8, "Socks", 200, 100));
        inventory.add(new CartProduct(9, "Wallet", 1000, 12));
        inventory.add(new CartProduct(10, "Jacket", 4500, 8));
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- User Cart Menu ---");
            System.out.println("1. Buy Products");
            System.out.println("2. Send the delivery of cart");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            int mainChoice = sc.nextInt();

            switch (mainChoice) {
                case 1:
                    buyProducts();
                    break;
                case 2:
                    handleDelivery();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void buyProducts() {
        System.out.println("\nAvailable Products:");
        for (CartProduct p : inventory) {
            System.out.println(p);
        }

        System.out.print("Enter Username: ");
        String username = sc.next();
        System.out.print("Choice (Product ID): ");
        int prodId = sc.nextInt();
        System.out.print("Ask qty: ");
        int buyQty = sc.nextInt();

        // Find product in inventory
        CartProduct selected = null;
        for (CartProduct p : inventory) {
            if (p.getId() == prodId) {
                selected = p;
                break;
            }
        }

        if (selected != null && selected.getQty() >= buyQty) {
            double totalAmount = selected.getPrice() * buyQty;
            System.out.println("Amount - " + totalAmount + "/-");

            // Deduct from inventory stock
            selected.setQty(selected.getQty() - buyQty);

            // Add to User's Cart
            userCarts.putIfAbsent(username, new ArrayList<>());
            userCarts.get(username).add(new CartProduct(selected.getId(), selected.getName(), selected.getPrice(), buyQty));
            
            System.out.println("Product added to " + username + "'s cart.");
        } else {
            System.out.println("Error: Invalid ID or Out of Stock!");
        }
    }

    static void handleDelivery() {
        if (userCarts.isEmpty()) {
            System.out.println("No carts available for delivery.");
            return;
        }

        System.out.println("Active Carts (Usernames): " + userCarts.keySet());
        System.out.print("Accept username: ");
        String user = sc.next();

        if (userCarts.containsKey(user)) {
            List<CartProduct> cart = userCarts.get(user);
            double bill = 0;
            System.out.println("\n--- Bill for " + user + " ---");
            for (CartProduct p : cart) {
                double subTotal = p.getPrice() * p.getQty();
                System.out.println(p.getName() + " | Qty: " + p.getQty() + " | Subtotal: " + subTotal);
                bill += subTotal;
            }
            System.out.println("Total Bill: " + bill + "/-");

            System.out.print("Do you want to deliver (y/n)? ");
            String confirm = sc.next();
            if (confirm.equalsIgnoreCase("y")) {
                userCarts.remove(user);
                System.out.println("Order delivered and cart deleted!");
            } else {
                System.out.println("Returning to main menu...");
            }
        } else {
            System.out.println("Username not found!");
        }
    }
}
