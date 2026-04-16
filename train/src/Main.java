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

        // GROUP BY TYPE
        public void groupBogiesByType() {

            System.out.println("\n===== GROUPED BOGIES BY TYPE =====");

            Map<String, List<Coach>> grouped =
                    coaches.stream()
                            .collect(Collectors.groupingBy(Coach::getType));

            for (String type : grouped.keySet()) {
                System.out.println("\nType: " + type);

                for (Coach c : grouped.get(type)) {
                    int capacity = coachCapacityMap.get(c.getCoachId());

                    System.out.println("Coach ID: " + c.getCoachId() +
                            ", Capacity: " + capacity);
                }
            }
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Train train = new Train(101, "Chennai Express");

        // ADD COACHES
        train.addCoach(new Coach("BG101", "Sleeper"), 72);
        train.addCoach(new Coach("BG102", "AC Chair"), 56);
        train.addCoach(new Coach("BG103", "Sleeper"), 72);
        train.addCoach(new Coach("BG104", "General"), 90);

        // GROUP BY TYPE
        train.groupBogiesByType();
    }
}