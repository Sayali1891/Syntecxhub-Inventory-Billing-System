import java.util.*;

public class InventoryBillingSystem {

    static HashMap<Integer, Item> inventory = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Inventory Billing System =====");
            System.out.println("1. Add Item");
            System.out.println("2. Update Stock");
            System.out.println("3. View Inventory");
            System.out.println("4. Generate Bill");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addItem();
                case 2 -> updateStock();
                case 3 -> viewInventory();
                case 4 -> generateBill();
                case 5 -> {
                    System.out.println("Thank you! Exiting system.");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void addItem() {
        System.out.print("Enter Item ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Item Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        inventory.put(id, new Item(id, name, price, qty));
        System.out.println("Item added successfully!");
    }

    static void updateStock() {
        System.out.print("Enter Item ID: ");
        int id = sc.nextInt();

        if (inventory.containsKey(id)) {
            System.out.print("Enter new quantity: ");
            int qty = sc.nextInt();
            inventory.get(id).quantity = qty;
            System.out.println("Stock updated!");
        } else {
            System.out.println("Item not found!");
        }
    }

    static void viewInventory() {
        System.out.println("\n--- Inventory List ---");
        System.out.println("ID\tName\tPrice\tQuantity");

        for (Item item : inventory.values()) {
            System.out.println(item.id + "\t" + item.name + "\t" + item.price + "\t" + item.quantity);
        }
    }

    static void generateBill() {
        ArrayList<Item> billItems = new ArrayList<>();
        double total = 0;

        while (true) {
            System.out.print("Enter Item ID (0 to finish): ");
            int id = sc.nextInt();

            if (id == 0) break;

            if (!inventory.containsKey(id)) {
                System.out.println("Item not found!");
                continue;
            }

            Item item = inventory.get(id);
            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();

            if (qty > item.quantity) {
                System.out.println("Insufficient stock!");
                continue;
            }

            item.quantity -= qty;
            billItems.add(new Item(id, item.name, item.price, qty));
            total += item.price * qty;
        }

        System.out.println("\n===== BILL =====");
        System.out.println("Item\tQty\tPrice\tTotal");

        for (Item i : billItems) {
            System.out.println(i.name + "\t" + i.quantity + "\t" + i.price + "\t" + (i.price * i.quantity));
        }

        System.out.println("-------------------------");
        System.out.println("Grand Total: ₹" + total);
        System.out.println("=========================");
    }
}
