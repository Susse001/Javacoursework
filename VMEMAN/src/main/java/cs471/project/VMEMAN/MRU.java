import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Implements Most-Recently-Used (MRU) page replacement.
 */
public class MRU {

    /**
     * Executes the MRU replacement algorithm.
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
                    int mru = Collections.max(lastUsed.entrySet(),
                            Map.Entry.comparingByValue()).getKey();

                    mem.remove(mru);
                    lastUsed.remove(mru);
                }

                mem.add(p);
            }

            lastUsed.put(p, time);
        }

        return (faults * 100.0) / pages.size();
    }
}
