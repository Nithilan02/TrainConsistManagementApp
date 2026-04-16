import java.util.*;
import java.util.stream.Collectors;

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
    }

    // Train Class
    static class Train {
        private int trainId;
        private String trainName;
        private ArrayList<Coach> coaches;
        private HashSet<String> coachIds;
        private HashMap<String, Integer> coachCapacityMap;

        public Train(int trainId, String trainName) {
            this.trainId = trainId;
            this.trainName = trainName;
            this.coaches = new ArrayList<>();
            this.coachIds = new HashSet<>();
            this.coachCapacityMap = new HashMap<>();
        }

        // ADD COACH
        public void addCoach(Coach coach, int capacity) {
            if (coachIds.contains(coach.getCoachId())) {
                System.out.println("Duplicate Coach ID not allowed: " + coach.getCoachId());
                return;
            }

            coaches.add(coach);
            coachIds.add(coach.getCoachId());
            coachCapacityMap.put(coach.getCoachId(), capacity);
        }

        // TOTAL CAPACITY USING REDUCE
        public void calculateTotalCapacity() {

            int total = coaches.stream()
                    .map(c -> coachCapacityMap.get(c.getCoachId()))
                    .reduce(0, (sum, cap) -> sum + cap);

            System.out.println("\n===== TOTAL TRAIN CAPACITY =====");
            System.out.println("Total Seats: " + total);
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Train train = new Train(101, "Chennai Express");

        // ADD COACHES
        train.addCoach(new Coach("BG101", "Sleeper"), 72);
        train.addCoach(new Coach("BG102", "AC Chair"), 56);
        train.addCoach(new Coach("BG103", "General"), 90);

        // CALCULATE TOTAL
        train.calculateTotalCapacity();
    }
}