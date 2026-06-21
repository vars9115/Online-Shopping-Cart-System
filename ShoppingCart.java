import java.util.*;

public class ShoppingCart {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<String, Double> products = new HashMap<>();
        products.put("Laptop", 50000.0);
        products.put("Mobile", 20000.0);
        products.put("Headphones", 2000.0);
        products.put("Mouse", 500.0);

        HashMap<String, Integer> cart = new HashMap<>();

        while (true) {
            System.out.println("\n=== Shopping Cart Menu ===");
            System.out.println("1. View Products");
            System.out.println("2. Add Item to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Calculate Total");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\nAvailable Products:");
                    for (String item : products.keySet()) {
                        System.out.println(item + " - Rs." + products.get(item));
                    }
                    break;

                case 2:
                    System.out.print("Enter product name: ");
                    String product = sc.nextLine();

                    if (products.containsKey(product)) {
                        System.out.print("Enter quantity: ");
                        int qty = sc.nextInt();

                        cart.put(product,
                                cart.getOrDefault(product, 0) + qty);

                        System.out.println("Item added successfully!");
                    } else {
                        System.out.println("Product not found!");
                    }
                    break;

                case 3:
                    System.out.println("\nCart Items:");
                    for (String item : cart.keySet()) {
                        System.out.println(item + " x " + cart.get(item));
                    }
                    break;

                case 4:
                    double total = 0;
                    for (String item : cart.keySet()) {
                        total += products.get(item) * cart.get(item);
                    }
                    System.out.println("Total Price: Rs." + total);
                    break;

                case 5:
                    System.out.println("Thank You for Shopping!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}