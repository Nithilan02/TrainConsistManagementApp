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

        // SORT BY ID (REQUIRED FOR BINARY SEARCH)
        public void sortById() {
            Collections.sort(coaches, Comparator.comparing(Coach::getCoachId));
        }

        // BINARY SEARCH
        public void binarySearchCoach(String targetId) {

            int left = 0;
            int right = coaches.size() - 1;

            while (left <= right) {

                int mid = (left + right) / 2;
                String midId = coaches.get(mid).getCoachId();

                if (midId.equals(targetId)) {
                    System.out.println("✅ Coach Found!");
                    System.out.println("Coach ID: " + midId);
                    System.out.println("Type: " + coaches.get(mid).getType());
                    return;
                }

                if (midId.compareTo(targetId) < 0) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

            System.out.println("❌ Coach not found.");
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Train train = new Train();

        // ADD COACHES (UNSORTED)
        train.addCoach(new Coach("BG705", "Sleeper"));
        train.addCoach(new Coach("BG701", "AC"));
        train.addCoach(new Coach("BG703", "General"));
        train.addCoach(new Coach("BG702", "FirstClass"));

        // SORT FIRST
        train.sortById();

        // SEARCH (existing)
        System.out.println("\nSearching BG703:");
        train.binarySearchCoach("BG703");

        // SEARCH (not existing)
        System.out.println("\nSearching BG999:");
        train.binarySearchCoach("BG999");
    }
}