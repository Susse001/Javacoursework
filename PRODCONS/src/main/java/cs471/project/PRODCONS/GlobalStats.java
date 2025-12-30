/**
 * Shared global statistics object updated by all consumers at termination.
 * Uses synchronized methods to ensure safe concurrent updates.
 */
public class GlobalStats {
    private final double[] storeTotals;
    private final double[] monthTotals;
    private double aggregate = 0.0;

    /**
     * Creates global statistics container.
     *
     * @param p Number of stores
     */
    public GlobalStats(int p) {
        storeTotals = new double[p + 1];
        monthTotals = new double[13];
    }

    /**
     * Merges the statistics from a consumer into the global totals.
     *
     * @param local The consumer's local statistics
     */
    public synchronized void addLocal(LocalStats local) {
        for (int i = 1; i < storeTotals.length; i++)
            storeTotals[i] += local.storeTotals[i];

        for (int m = 1; m <= 12; m++)
            monthTotals[m] += local.monthTotals[m];

        aggregate += local.aggregate;
    }

    /**
     * Prints a summary of all global statistics.
     */
    public synchronized void print() {
        System.out.println("\n=== GLOBAL STATISTICS ===");
        System.out.printf("Aggregate total: %.2f%n", aggregate);

        System.out.println("Store totals:");
        for (int i = 1; i < storeTotals.length; i++)
            System.out.printf("Store %d: %.2f%n", i, storeTotals[i]);

        System.out.println("\nMonth totals:");
        for (int m = 1; m <= 12; m++)
            System.out.printf("Month %02d: %.2f%n", m, monthTotals[m]);
    }

    /**
     * Returns the aggregate total of all sales across all consumers.
     *
     * @return the aggregate sales total
     */
    public synchronized double getAggregateTotal() {
        return aggregate;
    }

    /**
     * Returns store totals as a Map where:
     * key = store ID
     * value = total sales for that store
     *
     * @return Map<Integer, Double> of store totals
     */
    public synchronized java.util.Map<Integer, Double> getStoreTotals() {
        java.util.Map<Integer, Double> map = new java.util.HashMap<>();
        for (int i = 1; i < storeTotals.length; i++) {
            map.put(i, storeTotals[i]);
        }
        return map;
    }

    /**
     * Returns month totals as a Map where:
     * key = month number (1–12)
     * value = total sales for that month
     *
     * @return Map<Integer, Double> of month totals
     */
    public synchronized java.util.Map<Integer, Double> getMonthTotals() {
        java.util.Map<Integer, Double> map = new java.util.HashMap<>();
        for (int m = 1; m <= 12; m++) {
            map.put(m, monthTotals[m]);
        }
        return map;
    }

}
