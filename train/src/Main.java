import java.util.*;

public class Main {

    // Room Class
    static class Room {
        private String roomType;
        private double price;

        public Room(String roomType, double price) {
            this.roomType = roomType;
            this.price = price;
        }

        public String getRoomType() {
            return roomType;
        }

        public double getPrice() {
            return price;
        }

        public void displayRoom() {
            System.out.println("Room Type: " + roomType + ", Price: " + price);
        }
    }

    // Inventory Class
    static class Inventory {
        private HashMap<String, Integer> availability;

        public Inventory() {
            availability = new HashMap<>();
        }

        public void addRoom(String roomType, int count) {
            availability.put(roomType, count);
        }

        public int getAvailability(String roomType) {
            return availability.getOrDefault(roomType, 0);
        }
    }

    // Search Service (READ-ONLY)
    static class SearchService {
        public void searchAvailableRooms(List<Room> rooms, Inventory inventory) {
            System.out.println("\n===== AVAILABLE ROOMS =====");

            for (Room room : rooms) {
                int available = inventory.getAvailability(room.getRoomType());

                if (available > 0) {
                    room.displayRoom();
                    System.out.println("Available: " + available);
                }
            }
        }
    }

    // Reservation Class (Booking Request)
    static class Reservation {
        private String guestName;
        private String roomType;

        public Reservation(String guestName, String roomType) {
            this.guestName = guestName;
            this.roomType = roomType;
        }

        public void displayReservation() {
            System.out.println("Guest: " + guestName + ", Requested Room: " + roomType);
        }
    }

    // Booking Queue (FCFS)
    static class BookingQueue {
        private Queue<Reservation> queue;

        public BookingQueue() {
            queue = new LinkedList<>();
        }

        // Add request
        public void addRequest(Reservation reservation) {
            queue.offer(reservation);
            System.out.println("Booking request added for " + reservation.guestName);
        }

        // View queue (without removing)
        public void displayQueue() {
            System.out.println("\n===== BOOKING QUEUE =====");

            if (queue.isEmpty()) {
                System.out.println("No pending requests.");
                return;
            }

            for (Reservation r : queue) {
                r.displayReservation();
            }
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        // Booking Queue
        BookingQueue bookingQueue = new BookingQueue();

        // Incoming requests (FCFS)
        bookingQueue.addRequest(new Reservation("Alice", "Single"));
        bookingQueue.addRequest(new Reservation("Bob", "Suite"));
        bookingQueue.addRequest(new Reservation("Charlie", "Single"));

        // Display queue
        bookingQueue.displayQueue();
    }
}