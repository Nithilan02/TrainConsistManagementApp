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

            System.out.println("Coach added: " + coach.getCoachId() +
                    " | Capacity: " + capacity);
        }

        // SORT BY CAPACITY (DESC)
        public void sortCoachesByCapacity() {

            Collections.sort(coaches, new Comparator<Coach>() {
                @Override
                public int compare(Coach c1, Coach c2) {
                    int cap1 = coachCapacityMap.get(c1.getCoachId());
                    int cap2 = coachCapacityMap.get(c2.getCoachId());
                    return Integer.compare(cap2, cap1); // descending
                }
            });

            System.out.println("\nCoaches sorted by capacity (High → Low)");
        }

        // DISPLAY
        public void displaySummary() {
            System.out.println("\n===== TRAIN SUMMARY =====");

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

        // ADD COACHES
        train.addCoach(new Coach("BG101", "Sleeper"), 72);
        train.addCoach(new Coach("BG102", "AC Chair"), 56);
        train.addCoach(new Coach("BG103", "General"), 90);

        // SORT
        train.sortCoachesByCapacity();

        // DISPLAY
        train.displaySummary();
    }
}