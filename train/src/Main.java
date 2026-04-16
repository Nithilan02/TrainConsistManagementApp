import java.util.*;
import java.util.regex.*;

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
        private String trainId;
        private String trainName;
        private ArrayList<Coach> coaches = new ArrayList<>();
        private HashSet<String> coachIds = new HashSet<>();
        private HashMap<String, Integer> coachCapacityMap = new HashMap<>();

        public Train(String trainId, String trainName) {

            if (!validateTrainId(trainId)) {
                System.out.println("Invalid Train ID format: " + trainId);
                return;
            }

            this.trainId = trainId;
            this.trainName = trainName;
        }

        // VALIDATE TRAIN ID
        private boolean validateTrainId(String trainId) {
            String regex = "TRN-\\d{4}";
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(trainId);
            return matcher.matches();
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

        // DISPLAY
        public void displayTrain() {
            System.out.println("\nTrain ID: " + trainId);
            System.out.println("Train Name: " + trainName);
        }
    }

    // VALIDATE CARGO CODE (STATIC METHOD)
    public static boolean validateCargoCode(String code) {
        String regex = "CG-\\d{4}";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(code);
        return matcher.matches();
    }

    // MAIN METHOD
    public static void main(String[] args) {

        // VALID TRAIN
        Train train1 = new Train("TRN-1234", "Chennai Express");
        train1.displayTrain();

        // INVALID TRAIN
        Train train2 = new Train("TRAIN12", "Invalid Express");

        // VALID CARGO
        String cargo1 = "CG-5678";
        System.out.println("\nCargo " + cargo1 + " valid? " + validateCargoCode(cargo1));

        // INVALID CARGO
        String cargo2 = "CARGO99";
        System.out.println("Cargo " + cargo2 + " valid? " + validateCargoCode(cargo2));
    }
}