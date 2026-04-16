import java.util.*;

public class Main {

    // CUSTOM EXCEPTION
    static class InvalidCargoException extends Exception {
        public InvalidCargoException(String message) {
            super(message);
        }
    }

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

        private List<Coach> coaches = new ArrayList<>();
        private Map<String, String> cargoMap = new HashMap<>();

        // ADD COACH
        public void addCoach(Coach coach) {
            coaches.add(coach);
        }

        // VALIDATE CARGO RULE
        private void validateCargo(String type, String cargo) throws InvalidCargoException {

            switch (type) {
                case "Cylindrical":
                    if (!cargo.equalsIgnoreCase("Petroleum"))
                        throw new InvalidCargoException("Only Petroleum allowed for Cylindrical");
                    break;

                case "Open":
                    if (!cargo.equalsIgnoreCase("Coal"))
                        throw new InvalidCargoException("Only Coal allowed for Open");
                    break;

                case "Covered":
                    if (!cargo.equalsIgnoreCase("Goods"))
                        throw new InvalidCargoException("Only Goods allowed for Covered");
                    break;

                default:
                    throw new InvalidCargoException("Unknown bogie type");
            }
        }

        // SAFE ASSIGNMENT USING TRY-CATCH-FINALLY
        public void assignCargo(String coachId, String cargo) {

            try {
                for (Coach c : coaches) {

                    if (c.getCoachId().equals(coachId)) {

                        // Validate
                        validateCargo(c.getType(), cargo);

                        // Assign if valid
                        cargoMap.put(coachId, cargo);
                        System.out.println("✅ Cargo assigned: " + cargo + " → " + coachId);
                        return;
                    }
                }

                System.out.println("Coach not found: " + coachId);

            } catch (InvalidCargoException e) {

                System.out.println("❌ ERROR: " + e.getMessage());

            } finally {

                System.out.println("✔ Operation attempted for Coach: " + coachId);
            }
        }

        // DISPLAY
        public void displayCargo() {
            System.out.println("\n===== FINAL CARGO ASSIGNMENTS =====");

            for (String id : cargoMap.keySet()) {
                System.out.println("Coach: " + id + " → Cargo: " + cargoMap.get(id));
            }
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Train train = new Train();

        // ADD COACHES
        train.addCoach(new Coach("BG401", "Cylindrical"));
        train.addCoach(new Coach("BG402", "Open"));
        train.addCoach(new Coach("BG403", "Covered"));

        // VALID
        train.assignCargo("BG401", "Petroleum");

        // INVALID
        train.assignCargo("BG401", "Coal");

        // VALID
        train.assignCargo("BG402", "Coal");

        // DISPLAY
        train.displayCargo();
    }
}