import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

/**
 * Implements the First-In-First-Out (FIFO) page replacement algorithm.
 */
public class FIFO {

    /**
     * Executes the FIFO page replacement algorithm.
     */
    public static double run(java.util.List<Integer> pages, int frames) {
        Set<Integer> mem = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        int faults = 0;

        for (int p : pages) {
            if (!mem.contains(p)) {
                faults++;

                if (mem.size() == frames) {
                    int removed = queue.poll();
                    mem.remove(removed);
                }

                mem.add(p);
                queue.add(p);
            }
        }

        return (faults * 100.0) / pages.size();
    }
}