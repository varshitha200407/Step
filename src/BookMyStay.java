import java.util.*;

/**
 * Reservation represents a guest's booking request.
 *
 * @author Student
 * @version 5.0
 */
class Reservation {

    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void displayReservation() {
        System.out.println("Guest: " + guestName + " | Requested Room: " + roomType);
    }
}


/**
 * BookingRequestQueue manages booking requests using FIFO queue.
 *
 * @version 5.0
 */
class BookingRequestQueue {

    private Queue<Reservation> requestQueue;

    public BookingRequestQueue() {
        requestQueue = new LinkedList<>();
    }

    /**
     * Add a booking request to the queue
     */
    public void addRequest(Reservation reservation) {
        requestQueue.offer(reservation);
        System.out.println("Booking request received from " + reservation.getGuestName());
    }

    /**
     * Display all booking requests in arrival order
     */
    public void displayQueue() {

        System.out.println("\n--- Booking Request Queue (FIFO Order) ---");

        if (requestQueue.isEmpty()) {
            System.out.println("No booking requests available.");
            return;
        }

        for (Reservation reservation : requestQueue) {
            reservation.displayReservation();
        }
    }
}


/**
 * Book My Stay Application
 * Demonstrates booking request queue handling using FIFO principle.
 *
 * @author Student
 * @version 5.1
 */
public class UseCase5BookingRequestQueue {

    public static void main(String[] args) {

        System.out.println("=========================================");
        System.out.println("       Book My Stay - Version 5.1        ");
        System.out.println("   Booking Request Queue (FIFO System)   ");
        System.out.println("=========================================");

        // Initialize booking request queue
        BookingRequestQueue bookingQueue = new BookingRequestQueue();

        // Simulated booking requests
        Reservation r1 = new Reservation("Alice", "Single Room");
        Reservation r2 = new Reservation("Bob", "Double Room");
        Reservation r3 = new Reservation("Charlie", "Suite Room");

        // Add requests to queue
        bookingQueue.addRequest(r1);
        bookingQueue.addRequest(r2);
        bookingQueue.addRequest(r3);

        // Display queue contents
        bookingQueue.displayQueue();

        System.out.println("\nRequests stored in arrival order.");
        System.out.println("No room allocation performed at this stage.");
    }
}