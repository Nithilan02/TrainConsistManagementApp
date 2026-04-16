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

        // SORT TYPES USING Arrays.sort()
        public void sortBogieTypes() {

            // Step 1: Extract types into array
            String[] types = new String[coaches.size()];

            for (int i = 0; i < coaches.size(); i++) {
                types[i] = coaches.get(i).getType();
            }

            // Step 2: Sort array
            Arrays.sort(types);

            // Step 3: Display
            System.out.println("\nSorted Bogie Types (Alphabetical):");
            for (String type : types) {
                System.out.println(type);
            }
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Train train = new Train();

        train.addCoach(new Coach("BG601", "Sleeper"));
        train.addCoach(new Coach("BG602", "AC"));
        train.addCoach(new Coach("BG603", "General"));
        train.addCoach(new Coach("BG604", "FirstClass"));

        // SORT TYPES
        train.sortBogieTypes();
    }
}