package a;
import java.util.*;
import java.util.ArrayDeque;

class Item {
    private String code;
    private String name;
    private int quantity;
    
    public Item(String code, String name, int quantity) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
    }

    public String toString() {
        return code + " | " + name +  " | qty=" + quantity;
    }
}

class Truck { // Changed from lowercase 'truck' to 'Truck'
    private String plate;
    private String driver;
    
    public Truck(String plate, String driver) {
        this.plate = plate;
        this.driver = driver;
    }
    
    public String toString() {
        return plate + " | " + driver;
    }
}

public class pe { // Changed class name to lowercase 'pe' to match filename
    private static ArrayDeque<Item> warehouseStack = new ArrayDeque<>(); // Fixed variable name
    private static ArrayDeque<Truck> truckQueue = new ArrayDeque<>();
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        
        do {
            System.out.println("\n=== Warehouse Loading System ===");
            System.out.println("[1] Store item (push)");
            System.out.println("[2] View warehouse stack");
            System.out.println("[3] Register arriving truck (enqueue)");
            System.out.println("[4] View waiting trucks");
            System.out.println("[5] Load next truck (pop + poll)");
            System.out.println("[0] Exit");
            System.out.print("Enter Choice: "); // Removed println
            choice = sc.nextInt();
            sc.nextLine();
            
            switch (choice) {
                case 1: 
                    storeItem(sc);
                    break;
                case 2: 
                    viewWarehouseStack();
                    break;
                case 3:
                    registerTruck(sc);
                    break;
                case 4:
                    viewTrucks();
                    break;
                case 5:
                    loadNextTruck();
                    break;
                case 0: 
                    System.out.println("Exiting System..."); // Added semicolon
                    break;
                default: System.out.println("Invalid choice!"); // Added semicolon
            }
        } while(choice != 0);

        sc.close();
    }
    
    private static void storeItem(Scanner sc) {
        System.out.print("Enter item code: "); // Removed println
        String code = sc.nextLine();
        System.out.print("Enter item name: "); // Removed println
        String name = sc.nextLine();
        System.out.print("Enter quantity: "); // Removed println
        int qty = sc.nextInt();
        sc.nextLine();
        
        warehouseStack.push(new Item(code, name, qty));
        System.out.println("Item stored successfully."); // Fixed typo
    }
    
    private static void viewWarehouseStack() { // Removed 'Static' (should be 'static')
        if (warehouseStack.isEmpty()) {
            System.out.println("Warehouse is empty.");
            return;
        }    
        System.out.println("Top -> ");
        for (Item item : warehouseStack) {
            System.out.println(item);
        }
        System.out.println(" <- Bottom");
    }
    
    private static void registerTruck(Scanner sc) { // Changed to private
        System.out.print("Enter Truck plate: "); // Removed println
        String plate = sc.nextLine();
        System.out.print("Enter driver name: "); // Removed println
        String driver = sc.nextLine();
        
        Truck truck = new Truck(plate, driver);
        truckQueue.add(truck);
        System.out.println("Registered " + truck); // Added space
    }
    
    private static void viewTrucks() {
        if(truckQueue.isEmpty()) {
            System.out.println("No trucks waiting.");
            return;
        }
        System.out.println("FRONT ->");
        for (Truck truck : truckQueue) {
            System.out.println(truck);
        }
        System.out.println(" <- REAR");
    }
    
    private static void loadNextTruck() {
        if (warehouseStack.isEmpty() || truckQueue.isEmpty()) {
            System.out.println("Cannot load. Either no items or no trucks");
            return;    
        }
        
        Item item = warehouseStack.pop();
        Truck truck = truckQueue.poll();
        
        System.out.println("Loaded " + item + " -> " + truck); // Added spaces
        System.out.println("Remaining items in warehouse: " + warehouseStack.size()); // Fixed typo
        System.out.println("Remaining trucks waiting: " + truckQueue.size()); // Added colon
    }
}