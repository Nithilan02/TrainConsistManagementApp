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

        // Display Summary
        public void displaySummary() {
            System.out.println("===== TRAIN SUMMARY =====");
            System.out.println("Train ID: " + trainId);
            System.out.println("Train Name: " + trainName);
            System.out.println("Total Coaches: " + coaches.size());

            if (coaches.isEmpty()) {
                System.out.println("No coaches attached yet.");
            }
        }
    }

    // MAIN METHOD (ENTRY POINT)
    public static void main(String[] args) {

        // Initialize Train
        Train train = new Train(101, "Chennai Express");

        // Display initial consist summary
        train.displaySummary();
    }
}