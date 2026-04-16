import java.util.*;
import java.util.stream.*;

public class Main {

    // Coach Class
    static class Coach {
        private String coachId;
        private int capacity;

        public Coach(String coachId, int capacity) {
            this.coachId = coachId;
            this.capacity = capacity;
        }

        public int getCapacity() {
            return capacity;
        }
    }

    public static void main(String[] args) {

        List<Coach> coaches = new ArrayList<>();

        // CREATE LARGE DATASET
        for (int i = 1; i <= 100000; i++) {
            coaches.add(new Coach("BG" + i, (i % 100) + 50));
        }

        // =======================
        // LOOP APPROACH
        // =======================
        long startLoop = System.nanoTime();

        int countLoop = 0;
        for (Coach c : coaches) {
            if (c.getCapacity() >= 100) {
                countLoop++;
            }
        }

        long endLoop = System.nanoTime();
        long loopTime = endLoop - startLoop;

        // =======================
        // STREAM APPROACH
        // =======================
        long startStream = System.nanoTime();

        long countStream = coaches.stream()
                .filter(c -> c.getCapacity() >= 100)
                .count();

        long endStream = System.nanoTime();
        long streamTime = endStream - startStream;

        // =======================
        // RESULTS
        // =======================
        System.out.println("Loop Count: " + countLoop);
        System.out.println("Stream Count: " + countStream);

        System.out.println("\nLoop Time (ns): " + loopTime);
        System.out.println("Stream Time (ns): " + streamTime);
    }
}