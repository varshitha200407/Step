import java.util.*;

/**
 * Reservation represents a guest's booking request.
 *
 * @author Student
 * @version 6.0
 */
class Reservation {

    private String guestName;
    private String roomType;
    private String assignedRoomId;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.assignedRoomId = null; // assigned during allocation
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void assignRoom(String roomId) {
        this.assignedRoomId = roomId;
    }

    public void displayReservation() {
        System.out.println("Guest: " + guestName +
                " | Room Type: " + roomType +
                " | Assigned Room ID: " + (assignedRoomId != null ? assignedRoomId : "Pending"));
    }
}


/**
 * Centralized inventory manager for room availability.
 */
class RoomInventory {

    private HashMap<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single Room", 5);
        inventory.put("Double Room", 3);
        inventory.put("Suite Room", 2);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public boolean allocateRoom(String roomType) {
        int available = inventory.getOrDefault(roomType, 0);
        if (available > 0) {
            inventory.put(roomType, available - 1);
            return true;
        }
        return false;
    }

    public void displayInventory() {
        System.out.println("\n--- Current Room Inventory ---");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue() + " rooms available");
        }
    }
}


/**
 * Booking request queue using FIFO principle.
 */
class BookingRequestQueue {

    private Queue<Reservation> requestQueue;

    public BookingRequestQueue() {
        requestQueue = new LinkedList<>();
    }

    public void addRequest(Reservation reservation) {
        requestQueue.offer(reservation);
        System.out.println("Booking request received from " + reservation.getGuestName());
    }

    public Reservation getNextRequest() {
        return requestQueue.poll();
    }

    public boolean hasRequests() {
        return !requestQueue.isEmpty();
    }
}


/**
 * Allocation service assigns rooms safely ensuring uniqueness and updating inventory.
 */
class RoomAllocationService {

    private RoomInventory inventory;
    private HashMap<String, Set<String>> allocatedRooms;
    private int roomCounter; // for generating unique IDs

    public RoomAllocationService(RoomInventory inventory) {
        this.inventory = inventory;
        this.allocatedRooms = new HashMap<>();
        this.roomCounter = 100; // starting room ID
    }

    public boolean allocate(Reservation reservation) {

        String roomType = reservation.getRoomType();
        if (inventory.getAvailability(roomType) > 0) {

            // generate unique room ID
            String roomId = roomType.substring(0, 1).toUpperCase() + roomCounter++;

            // initialize set if not exists
            allocatedRooms.putIfAbsent(roomType, new HashSet<>());

            // ensure uniqueness
            Set<String> assigned = allocatedRooms.get(roomType);
            if (assigned.contains(roomId)) {
                return false; // should not happen
            }

            assigned.add(roomId);

            // update reservation
            reservation.assignRoom(roomId);

            // decrement inventory
            inventory.allocateRoom(roomType);

            return true;
        }

        return false;
    }

    public void displayAllocatedRooms() {
        System.out.println("\n--- Allocated Rooms ---");
        for (Map.Entry<String, Set<String>> entry : allocatedRooms.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}


/**
 * Book My Stay Application
 * Demonstrates booking requests, room allocation, and inventory update.
 */
public class UseCase6RoomAllocationService {

    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("      Book My Stay - Version 6.1            ");
        System.out.println("   Reservation Confirmation & Allocation    ");
        System.out.println("============================================");

        RoomInventory inventory = new RoomInventory();
        BookingRequestQueue bookingQueue = new BookingRequestQueue();
        RoomAllocationService allocationService = new RoomAllocationService(inventory);

        // Simulated booking requests
        bookingQueue.addRequest(new Reservation("Alice", "Single Room"));
        bookingQueue.addRequest(new Reservation("Bob", "Double Room"));
        bookingQueue.addRequest(new Reservation("Charlie", "Suite Room"));
        bookingQueue.addRequest(new Reservation("David", "Single Room"));
        bookingQueue.addRequest(new Reservation("Eve", "Suite Room"));

        System.out.println("\nProcessing booking requests...");

        while (bookingQueue.hasRequests()) {
            Reservation reservation = bookingQueue.getNextRequest();
            boolean success = allocationService.allocate(reservation);

            if (success) {
                System.out.println("Reservation confirmed for " + reservation.getGuestName());
            } else {
                System.out.println("No available rooms for " + reservation.getGuestName() +
                        " (" + reservation.getRoomType() + ")");
            }

            reservation.displayReservation();
        }

        // Display allocated rooms
        allocationService.displayAllocatedRooms();

        // Display remaining inventory
        inventory.displayInventory();

        System.out.println("\nAll booking requests processed successfully.");
    }
}