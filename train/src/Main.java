import java.util.*;

public class Main {

    // Coach Class
    static class Coach {
        private String coachId;
        private String type;

        public Coach(String coachId, String type) {
            this.coachId = coachId;
            this.type = type;
        }

        public String getCoachId() {
            return coachId;
        }

        public String getType() {
            return type;
        }

        public void displayCoach() {
            System.out.println("Coach ID: " + coachId + ", Type: " + type);
        }
    }

    // Train Class
    static class Train {
        private int trainId;
        private String trainName;
        private ArrayList<Coach> coaches;
        private HashSet<String> coachIds;
        private HashMap<String, Integer> coachCapacityMap; // NEW

        public Train(int trainId, String trainName) {
            this.trainId = trainId;
            this.trainName = trainName;
            this.coaches = new ArrayList<>();
            this.coachIds = new HashSet<>();
            this.coachCapacityMap = new HashMap<>();
        }

        // ADD COACH WITH CAPACITY
        public void addCoach(Coach coach, int capacity) {

            if (coachIds.contains(coach.getCoachId())) {
                System.out.println("Duplicate Coach ID not allowed: " + coach.getCoachId());
                return;
            }

            coaches.add(coach);
            coachIds.add(coach.getCoachId());
            coachCapacityMap.put(coach.getCoachId(), capacity);

            System.out.println("Coach added: " + coach.getCoachId() +
                    " | Capacity: " + capacity);
        }

        // REMOVE COACH
        public void removeCoach(String coachId) {
            boolean removed = coaches.removeIf(c -> c.getCoachId().equals(coachId));

            if (removed) {
                coachIds.remove(coachId);
                coachCapacityMap.remove(coachId); // IMPORTANT
                System.out.println("Coach removed: " + coachId);
            } else {
                System.out.println("Coach not found: " + coachId);
            }
        }

        // GET CAPACITY
        public void getCoachCapacity(String coachId) {
            if (coachCapacityMap.containsKey(coachId)) {
                System.out.println("Capacity of " + coachId + " = "
                        + coachCapacityMap.get(coachId));
            } else {
                System.out.println("Coach not found: " + coachId);
            }
        }

        // DISPLAY SUMMARY
        public void displaySummary() {
            System.out.println("\n===== TRAIN SUMMARY =====");
            System.out.println("Train ID: " + trainId);
            System.out.println("Train Name: " + trainName);

            for (Coach c : coaches) {
                int capacity = coachCapacityMap.get(c.getCoachId());
                System.out.println("Coach ID: " + c.getCoachId() +
                        ", Type: " + c.getType() +
                        ", Capacity: " + capacity);
            }
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Train train = new Train(101, "Chennai Express");

        // ADD COACHES WITH CAPACITY
        train.addCoach(new Coach("BG101", "Sleeper"), 72);
        train.addCoach(new Coach("BG102", "AC"), 48);

        // TRY DUPLICATE
        train.addCoach(new Coach("BG101", "General"), 90);

        // CHECK CAPACITY
        train.getCoachCapacity("BG101");

        // REMOVE
        train.removeCoach("BG102");

        // DISPLAY FINAL STATE
        train.displaySummary();
    }
}