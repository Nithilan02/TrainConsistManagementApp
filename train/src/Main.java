import java.util.ArrayList;
import java.util.HashSet;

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
        private HashSet<String> coachIds; // ensures uniqueness

        public Train(int trainId, String trainName) {
            this.trainId = trainId;
            this.trainName = trainName;
            this.coaches = new ArrayList<>();
            this.coachIds = new HashSet<>();
        }

        // ADD COACH (with uniqueness check)
        public void addCoach(Coach coach) {
            if (coachIds.contains(coach.getCoachId())) {
                System.out.println("Duplicate Coach ID not allowed: " + coach.getCoachId());
                return;
            }

            coaches.add(coach);
            coachIds.add(coach.getCoachId());

            System.out.println("Coach added: " + coach.getCoachId());
        }

        // REMOVE COACH
        public void removeCoach(String coachId) {
            boolean removed = coaches.removeIf(c -> c.getCoachId().equals(coachId));

            if (removed) {
                coachIds.remove(coachId); // keep set in sync
                System.out.println("Coach removed: " + coachId);
            } else {
                System.out.println("Coach not found: " + coachId);
            }
        }

        // CHECK EXISTENCE (optimized using HashSet)
        public void checkCoach(String coachId) {
            if (coachIds.contains(coachId)) {
                System.out.println("Coach exists: " + coachId);
            } else {
                System.out.println("Coach does NOT exist: " + coachId);
            }
        }

        // DISPLAY SUMMARY
        public void displaySummary() {
            System.out.println("\n===== TRAIN SUMMARY =====");
            System.out.println("Train ID: " + trainId);
            System.out.println("Train Name: " + trainName);
            System.out.println("Total Coaches: " + coaches.size());

            if (coaches.isEmpty()) {
                System.out.println("No coaches attached yet.");
            } else {
                System.out.println("Coach List:");
                for (Coach c : coaches) {
                    c.displayCoach();
                }
            }
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Train train = new Train(101, "Chennai Express");

        // ADD bogies
        train.addCoach(new Coach("BG101", "Sleeper"));
        train.addCoach(new Coach("BG102", "AC"));

        // TRY DUPLICATE
        train.addCoach(new Coach("BG101", "General")); // should be rejected

        // CHECK
        train.checkCoach("BG102");

        // REMOVE
        train.removeCoach("BG102");

        // DISPLAY FINAL STATE
        train.displaySummary();
    }
}