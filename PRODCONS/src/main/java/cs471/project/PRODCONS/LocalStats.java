/**
 * Stores per-consumer local statistics accumulated during processing of records.
 */
public class LocalStats {
    public final double[] storeTotals;
    public final double[] monthTotals;
    public double aggregate = 0.0;

    /**
     * Creates a LocalStats container.
     *
     * @param p Number of stores
     */
    public LocalStats(int p) {
        storeTotals = new double[p + 1];
        monthTotals = new double[13];
    }

    /**
     * Adds a SalesItem to this consumer's local statistics.
     *
     * @param r SalesItem to incorporate
     */
    public void add(SalesItem r) {
        storeTotals[r.storeId] += r.amount;
        monthTotals[r.mm] += r.amount;
        aggregate += r.amount;
    }
}
