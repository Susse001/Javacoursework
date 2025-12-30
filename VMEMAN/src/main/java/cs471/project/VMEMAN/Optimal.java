import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Implements the Optimal page replacement algorithm.
 */
public class Optimal {

    /**
     * Executes the Optimal replacement algorithm.
     */
    public static double run(List<Integer> pages, int frames) {
        Set<Integer> mem = new HashSet<>();
        int faults = 0;

        for (int i = 0; i < pages.size(); i++) {
            int p = pages.get(i);

            if (!mem.contains(p)) {
                faults++;

                if (mem.size() == frames) {
                    int pageToRemove = -1;
                    int farthestUse = -1;

                    for (int m : mem) {
                        int next = pages.subList(i + 1, pages.size()).indexOf(m);

                        if (next == -1) {
                            pageToRemove = m;
                            break;
                        }
                        if (next > farthestUse) {
                            farthestUse = next;
                            pageToRemove = m;
                        }
                    }

                    mem.remove(pageToRemove);
                }

                mem.add(p);
            }
        }

        return (faults * 100.0) / pages.size();
    }
}