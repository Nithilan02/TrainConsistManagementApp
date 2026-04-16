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

        private ArrayList<Coach> coaches = new ArrayList<>();
        private HashMap<String, Integer> coachCapacityMap = new HashMap<>();
        private HashMap<String, String> cargoMap = new HashMap<>(); // coachId → cargo

        // ADD COACH
        public void addCoach(Coach coach, int capacity) {
            coaches.add(coach);
            coachCapacityMap.put(coach.getCoachId(), capacity);
        }

        // VALIDATE CARGO BASED ON TYPE
        private boolean isValidCargo(String coachType, String cargo) {

            switch (coachType) {
                case "Cylindrical":
                    return cargo.equalsIgnoreCase("Petroleum");

                case "Open":
                    return cargo.equalsIgnoreCase("Coal") ||
                            cargo.equalsIgnoreCase("Minerals");

                case "Covered":
                    return cargo.equalsIgnoreCase("Food") ||
                            cargo.equalsIgnoreCase("Goods");

                default:
                    return false;
            }
        }

        // ASSIGN CARGO
        public void assignCargo(String coachId, String cargo) {

            for (Coach c : coaches) {

                if (c.getCoachId().equals(coachId)) {

                    if (!isValidCargo(c.getType(), cargo)) {
                        System.out.println("❌ Invalid cargo '" + cargo +
                                "' for bogie type '" + c.getType() + "'");
                        return;
                    }

                    cargoMap.put(coachId, cargo);
                    System.out.println("✅ Cargo '" + cargo +
                            "' assigned to " + coachId);
                    return;
                }
            }

            System.out.println("Coach not found: " + coachId);
        }

        // DISPLAY
        public void displayCargoAssignments() {
            System.out.println("\n===== CARGO ASSIGNMENTS =====");

            for (String coachId : cargoMap.keySet()) {
                System.out.println("Coach: " + coachId +
                        " → Cargo: " + cargoMap.get(coachId));
            }
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Train train = new Train();

        // ADD COACHES
        train.addCoach(new Coach("BG201", "Cylindrical"), 100);
        train.addCoach(new Coach("BG202", "Open"), 120);
        train.addCoach(new Coach("BG203", "Covered"), 80);

        // VALID ASSIGNMENT
        train.assignCargo("BG201", "Petroleum");

        // INVALID ASSIGNMENT
        train.assignCargo("BG201", "Coal");

        // VALID
        train.assignCargo("BG202", "Coal");

        // DISPLAY
        train.displayCargoAssignments();
    }
}