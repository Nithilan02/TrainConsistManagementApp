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

        private List<Coach> coaches = new ArrayList<>();

        // ADD COACH
        public void addCoach(Coach coach) {
            coaches.add(coach);
        }

        // LINEAR SEARCH
        public void searchCoachById(String targetId) {

            System.out.println("\nSearching for Coach ID: " + targetId);

            for (Coach c : coaches) {
                if (c.getCoachId().equals(targetId)) {
                    System.out.println("✅ Coach Found!");
                    System.out.println("Coach ID: " + c.getCoachId());
                    System.out.println("Type: " + c.getType());
                    return;
                }
            }

            System.out.println("❌ Coach not found.");
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Train train = new Train();

        // ADD COACHES
        train.addCoach(new Coach("BG701", "Sleeper"));
        train.addCoach(new Coach("BG702", "AC"));
        train.addCoach(new Coach("BG703", "General"));

        // SEARCH (existing)
        train.searchCoachById("BG702");

        // SEARCH (not existing)
        train.searchCoachById("BG999");
    }
}