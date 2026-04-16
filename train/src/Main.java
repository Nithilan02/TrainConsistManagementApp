import java.util.*;

public class Main {

    // CUSTOM EXCEPTION
    static class EmptyTrainException extends Exception {
        public EmptyTrainException(String message) {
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

        // ADD COACH
        public void addCoach(Coach coach) {
            coaches.add(coach);
        }

        // VALIDATE BEFORE SEARCH
        private void validateNotEmpty() throws EmptyTrainException {
            if (coaches.isEmpty()) {
                throw new EmptyTrainException("Train has no bogies. Cannot perform search.");
            }
        }

        // SAFE SEARCH (LINEAR)
        public void searchCoach(String id) {

            try {
                // FAIL-FAST CHECK
                validateNotEmpty();

                for (Coach c : coaches) {
                    if (c.getCoachId().equals(id)) {
                        System.out.println("✅ Found Coach: " + id);
                        return;
                    }
                }

                System.out.println("❌ Coach not found.");

            } catch (EmptyTrainException e) {
                System.out.println("⚠ ERROR: " + e.getMessage());
            }
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Train train = new Train();

        // SEARCH WITHOUT ADDING (ERROR CASE)
        train.searchCoach("BG801");

        // ADD COACHES
        train.addCoach(new Coach("BG801", "Sleeper"));
        train.addCoach(new Coach("BG802", "AC"));

        // SEARCH AGAIN (VALID)
        train.searchCoach("BG802");
    }
}