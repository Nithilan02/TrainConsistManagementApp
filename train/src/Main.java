import java.util.*;

public class Main {

    // Coach Class
    static class Coach {
        private String coachId;
        private int capacity;

        public Coach(String coachId, int capacity) {
            this.coachId = coachId;
            this.capacity = capacity;
        }

        public String getCoachId() {
            return coachId;
        }

        public int getCapacity() {
            return capacity;
        }
    }

    // Train Class
    static class Train {

        private List<Coach> coaches = new ArrayList<>();

        // ADD COACH
        public void addCoach(Coach coach) {
            coaches.add(coach);
        }

        // BUBBLE SORT (ASCENDING)
        public void sortByCapacityBubble() {

            int n = coaches.size();

            for (int i = 0; i < n - 1; i++) {

                for (int j = 0; j < n - i - 1; j++) {

                    if (coaches.get(j).getCapacity() > coaches.get(j + 1).getCapacity()) {

                        // SWAP
                        Coach temp = coaches.get(j);
                        coaches.set(j, coaches.get(j + 1));
                        coaches.set(j + 1, temp);
                    }
                }
            }

            System.out.println("\nCoaches sorted using Bubble Sort (Low → High)");
        }

        // DISPLAY
        public void display() {
            for (Coach c : coaches) {
                System.out.println("Coach: " + c.getCoachId() +
                        ", Capacity: " + c.getCapacity());
            }
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Train train = new Train();

        train.addCoach(new Coach("BG501", 72));
        train.addCoach(new Coach("BG502", 56));
        train.addCoach(new Coach("BG503", 90));
        train.addCoach(new Coach("BG504", 60));

        System.out.println("Before Sorting:");
        train.display();

        // BUBBLE SORT
        train.sortByCapacityBubble();

        System.out.println("\nAfter Sorting:");
        train.display();
    }
}