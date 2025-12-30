import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

/**
 * Implements Least-Recently-Used (LRU) page replacement.
 */
public class LRU {

    /**
     * Executes the LRU replacement algorithm.
     */
    public static double run(java.util.List<Integer> pages, int frames) {
        Map<Integer, Integer> lastUsed = new HashMap<>();
        Set<Integer> mem = new HashSet<>();
        int faults = 0;
        int time = 0;

        for (int p : pages) {
            time++;

            if (!mem.contains(p)) {
                faults++;

                if (mem.size() == frames) {
                    int lru = Collections.min(lastUsed.entrySet(),
                            Map.Entry.comparingByValue()).getKey();

                    mem.remove(lru);
                    lastUsed.remove(lru);
                }

                mem.add(p);
            }

            lastUsed.put(p, time);
        }

        return (faults * 100.0) / pages.size();
    }
}