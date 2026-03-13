import java.util.HashMap;
import java.util.Map;

/**
 * RoomInventory manages centralized room availability
 * using a HashMap structure.
 *
 * @author Student
 * @version 3.0
 */
class RoomInventory {

    private HashMap<String, Integer> inventory;

    /**
     * Constructor initializes room availability
     */
    public RoomInventory() {

        inventory = new HashMap<>();

        inventory.put("Single Room", 5);
        inventory.put("Double Room", 3);
        inventory.put("Suite Room", 2);
    }

    /**
     * Retrieve availability for a specific room type
     */
    public int getAvailability(String roomType) {

        if (inventory.containsKey(roomType)) {
            return inventory.get(roomType);
        }

        return 0;
    }

    /**
     * Update availability for a specific room type
     */
    public void updateAvailability(String roomType, int count) {

        if (inventory.containsKey(roomType)) {
            inventory.put(roomType, count);
        }
    }

    /**
     * Display the current inventory state
     */
    public void displayInventory() {

        System.out.println("\n--- Current Room Inventory ---");

        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {

            System.out.println(entry.getKey() + " : "
                    + entry.getValue() + " rooms available");
        }
    }
}


/**
 * Book My Stay Application
 * Demonstrates centralized inventory management using HashMap.
 *
 * @author Student
 * @version 3.1
 */
public class UseCase3InventorySetup {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("      Book My Stay - Version 3.1     ");
        System.out.println("  Centralized Room Inventory System  ");
        System.out.println("=====================================");

        // Initialize inventory
        RoomInventory inventory = new RoomInventory();

        // Display initial inventory
        inventory.displayInventory();

        // Update availability example
        System.out.println("\nUpdating Suite Room availability...");

        inventory.updateAvailability("Suite Room", 4);

        // Display updated inventory
        inventory.displayInventory();

        System.out.println("\nApplication terminated successfully.");
    }
}