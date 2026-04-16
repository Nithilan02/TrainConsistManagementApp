import java.util.*;

public class Main {

    // CUSTOM EXCEPTION
    static class InvalidCapacityException extends Exception {
        public InvalidCapacityException(String message) {
            super(message);
        }
    }

    // Coach Class
    static class Coach {
        private String coachId;
        private int capacity;

        public Coach(String coachId, int capacity) throws InvalidCapacityException {

            if (capacity <= 0) {
                throw new InvalidCapacityException(
                        "Invalid capacity for Coach " + coachId + ": " + capacity);
            }

            this.coachId = coachId;
            this.capacity = capacity;
        }

        public String getCoachId() {
            return coachId;
        }

        public int getCapacity() {
            return capacity;
        }
    }

    // Train Class
    static class Train {
        private List<Coach> coaches = new ArrayList<>();

        public void addCoach(String coachId, int capacity) {
            try {
                Coach coach = new Coach(coachId, capacity);
                coaches.add(coach);
                System.out.println("Coach added: " + coachId +
                        " | Capacity: " + capacity);
            } catch (InvalidCapacityException e) {
                System.out.println("❌ ERROR: " + e.getMessage());
            }
        }

        public void displayCoaches() {
            System.out.println("\n===== VALID COACHES =====");

            for (Coach c : coaches) {
                System.out.println("Coach ID: " + c.getCoachId() +
                        ", Capacity: " + c.getCapacity());
            }
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Train train = new Train();

        // VALID
        train.addCoach("BG301", 72);

        // INVALID (zero)
        train.addCoach("BG302", 0);

        // INVALID (negative)
        train.addCoach("BG303", -10);

        // VALID
        train.addCoach("BG304", 50);

        // DISPLAY
        train.displayCoaches();
    }
}