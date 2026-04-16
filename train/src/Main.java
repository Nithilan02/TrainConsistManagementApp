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

    // Inventory Class (stores availability)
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

        public Set<String> getAllRoomTypes() {
            return availability.keySet();
        }
    }

    // Search Service (READ-ONLY)
    static class SearchService {

        public void searchAvailableRooms(List<Room> rooms, Inventory inventory) {

            System.out.println("\n===== AVAILABLE ROOMS =====");

            boolean found = false;

            for (Room room : rooms) {
                int available = inventory.getAvailability(room.getRoomType());

                // FILTER unavailable rooms
                if (available > 0) {
                    room.displayRoom();
                    System.out.println("Available: " + available);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No rooms available.");
            }
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        // Room Data
        List<Room> rooms = new ArrayList<>();
        rooms.add(new Room("Single", 2000));
        rooms.add(new Room("Double", 3500));
        rooms.add(new Room("Suite", 6000));

        // Inventory Data
        Inventory inventory = new Inventory();
        inventory.addRoom("Single", 5);
        inventory.addRoom("Double", 0); // unavailable
        inventory.addRoom("Suite", 2);

        // Search
        SearchService searchService = new SearchService();
        searchService.searchAvailableRooms(rooms, inventory);
    }
}