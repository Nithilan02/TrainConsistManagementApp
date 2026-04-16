import java.util.ArrayList;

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

        public Train(int trainId, String trainName) {
            this.trainId = trainId;
            this.trainName = trainName;
            this.coaches = new ArrayList<>();
        }

        // ADD COACH
        public void addCoach(Coach coach) {
            coaches.add(coach);
            System.out.println("Coach added: " + coach.getCoachId());
        }

        // REMOVE COACH
        public void removeCoach(String coachId) {
            boolean removed = coaches.removeIf(c -> c.getCoachId().equals(coachId));
            if (removed) {
                System.out.println("Coach removed: " + coachId);
            } else {
                System.out.println("Coach not found: " + coachId);
            }
        }

        // CHECK EXISTENCE
        public void checkCoach(String coachId) {
            for (Coach c : coaches) {
                if (c.getCoachId().equals(coachId)) {
                    System.out.println("Coach exists: " + coachId);
                    return;
                }
            }
            System.out.println("Coach does NOT exist: " + coachId);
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
        train.addCoach(new Coach("B1", "Sleeper"));
        train.addCoach(new Coach("B2", "AC"));
        train.addCoach(new Coach("B3", "General"));

        // CHECK bogie
        train.checkCoach("B2");

        // REMOVE bogie
        train.removeCoach("B3");

        // DISPLAY FINAL STATE
        train.displaySummary();
    }
}