
import java.util.*;

class ProductInventorySystem {

    static HashSet<String> categories = new HashSet<>();
    static TreeSet<String> sortedCategories = new TreeSet<>();
    static LinkedHashSet<String> productNames = new LinkedHashSet<>();

    static HashMap<Integer, Integer> inventory = new HashMap<>();
    static HashMap<Integer, String> names = new HashMap<>();
    static HashMap<Integer, String> productCategories = new HashMap<>();
    static HashMap<Integer, Double> prices = new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== PRODUCT INVENTORY SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. Display All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product Quantity");
            System.out.println("5. Sell Product");
            System.out.println("6. Remove Product");
            System.out.println("7. Add Product Category");
            System.out.println("8. Display Unique Categories");
            System.out.println("9. Display Sorted Categories");
            System.out.println("10. Display Recently Added Products");
            System.out.println("11. Generate Inventory Report");
            System.out.println("12. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addProduct();
                    break;

                case 2:
                    displayProducts();
                    break;

                case 3:
                    searchProduct();
                    break;

                case 4:
                    updateQuantity();
                    break;

                case 5:
                    sellProduct();
                    break;

                case 6:
                    removeProduct();
                    break;

                case 7:
                    addCategory();
                    break;

                case 8:
                    displayCategories();
                    break;

                case 9:
                    displaySortedCategories();
                    break;

                case 10:
                    displayRecentlyAdded();
                    break;

                case 11:
                    generateReport();
                    break;

                case 12:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 12);
    }

    static void addProduct() {

        System.out.print("Product ID: ");
        int id = sc.nextInt();

        if (inventory.containsKey(id)) {
            System.out.println("Product ID Already Exists!");
            return;
        }

        sc.nextLine();

        System.out.print("Product Name: ");
        String name = sc.nextLine();

        System.out.print("Category: ");
        String category = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        System.out.print("Quantity: ");
        int quantity = sc.nextInt();

        if (price < 0 || quantity < 0) {
            System.out.println("Invalid Price or Quantity!");
            return;
        }

        inventory.put(id, quantity);
        names.put(id, name);
        productCategories.put(id, category);
        prices.put(id, price);

        categories.add(category);
        productNames.add(name);

        System.out.println("Product Added Successfully!");
    }

    static void displayProducts() {

        if (inventory.isEmpty()) {
            System.out.println("No Products Available!");
            return;
        }

        System.out.println("\nID\tName\tCategory\tPrice\tQuantity");

        for (int id : inventory.keySet()) {
            System.out.println(
                id + "\t" +
                names.get(id) + "\t" +
                productCategories.get(id) + "\t" +
                prices.get(id) + "\t" +
                inventory.get(id)
            );
        }

        System.out.println("Total Products: " + inventory.size());
    }

    static void searchProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (inventory.containsKey(id)) {
            System.out.println("Product Name: " + names.get(id));
            System.out.println("Category: " + productCategories.get(id));
            System.out.println("Price: " + prices.get(id));
            System.out.println("Quantity: " + inventory.get(id));
        } else {
            System.out.println("Product Not Found!");
        }
    }

    static void updateQuantity() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (inventory.containsKey(id)) {

            System.out.print("Enter New Stock Quantity: ");
            int quantity = sc.nextInt();

            if (quantity < 0) {
                System.out.println("Quantity Cannot Be Negative!");
            } else {
                inventory.put(id, inventory.get(id) + quantity);
                System.out.println("Stock Updated Successfully!");
            }

        } else {
            System.out.println("Product Not Found!");
        }
    }

    static void sellProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (inventory.containsKey(id)) {

            System.out.print("Enter Quantity Sold: ");
            int sold = sc.nextInt();

            int available = inventory.get(id);

            if (sold <= 0) {
                System.out.println("Enter a Valid Quantity!");
            } else if (sold <= available) {

                inventory.put(id, available - sold);

                System.out.println("Sale Completed Successfully!");
                System.out.println("Product: " + names.get(id));
                System.out.println("Remaining Quantity: " + inventory.get(id));

            } else {
                System.out.println("Insufficient Stock!");
            }

        } else {
            System.out.println("Product Not Found!");
        }
    }

    static void removeProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (inventory.containsKey(id)) {

            String name = names.get(id);
            String category = productCategories.get(id);

            inventory.remove(id);
            names.remove(id);
            prices.remove(id);
            productCategories.remove(id);

            boolean nameExists = names.containsValue(name);
            boolean categoryExists = productCategories.containsValue(category);

            if (!nameExists) {
                productNames.remove(name);
            }

            if (!categoryExists) {
                categories.remove(category);
            }

            System.out.println("Product Removed Successfully!");

        } else {
            System.out.println("Product Not Found!");
        }
    }

    static void addCategory() {

        sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        if (categories.add(category)) {
            System.out.println("Category Added Successfully!");
        } else {
            System.out.println("Category Already Exists!");
        }
    }

    static void displayCategories() {

        System.out.println("\n----- PRODUCT CATEGORIES -----");

        for (String category : categories) {
            System.out.println(category);
        }

        System.out.println("Total Unique Categories: " + categories.size());
    }

    static void displaySortedCategories() {

        sortedCategories.clear();
        sortedCategories.addAll(categories);

        System.out.println("\n----- SORTED CATEGORIES -----");

        System.out.println("Ascending Order: " + sortedCategories);
        System.out.println("First Category: " + sortedCategories.first());
        System.out.println("Last Category: " + sortedCategories.last());
        System.out.println("Descending Order: " + sortedCategories.descendingSet());
    }

    static void displayRecentlyAdded() {

        System.out.println("\n----- RECENTLY ADDED PRODUCTS -----");

        for (String name : productNames) {
            System.out.println(name);
        }
    }

    static void generateReport() {

        int total = 0;
        int highest = -1;
        int highestId = -1;

        System.out.println("\n----- INVENTORY REPORT -----");

        displayProducts();

        System.out.println("\nProducts With Quantity Below 5:");

        for (int id : inventory.keySet()) {

            int quantity = inventory.get(id);

            if (quantity < 5) {
                System.out.println(names.get(id) + " - " + quantity);
            }

            total += quantity;

            if (quantity > highest) {
                highest = quantity;
                highestId = id;
            }
        }

        System.out.println("\nTotal Product Units: " + total);

        if (highestId != -1) {
            System.out.println("Highest Stock Product: " + names.get(highestId));
            System.out.println("Highest Quantity: " + highest);
        }

        System.out.println("Unique Categories: " + categories);
        System.out.println("Total Categories: " + categories.size());
    }
}
