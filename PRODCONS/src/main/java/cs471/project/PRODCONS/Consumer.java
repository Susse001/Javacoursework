import java.util.concurrent.BlockingQueue;

/**
 * Consumer thread that retrieves sales records from the shared queue,
 * computes local statistics, and contributes them to global statistics upon completion.
 */
public class Consumer extends Thread {
    private final int id;
    private final BlockingQueue<SalesItem> queue;
    private final LocalStats localStats;
    private final GlobalStats globalStats;

    /**
     * Creates a new Consumer.
     *
     * @param id        Consumer thread ID
     * @param queue     Shared BlockingQueue from which to consume
     * @param p         Number of stores (for stats array sizing)
     * @param globalStats Global statistics aggregation object
     */
    public Consumer(int id, BlockingQueue<SalesItem> queue, int p, GlobalStats globalStats) {
        this.id = id;
        this.queue = queue;
        this.globalStats = globalStats;
        this.localStats = new LocalStats(p);
        setName("Consumer-" + id);
    }

    /**
     * Repeatedly consumes records until a poison pill is encountered.
     * Upon completion, merges local stats into global stats.
     */
    @Override
    public void run() {
        try {
            while (true) {
                SalesItem r = queue.take();

                if (r.isPoison()) break;

                localStats.add(r);
            }

            globalStats.addLocal(localStats);

            System.out.printf("Consumer %d local total: %.2f%n", id, localStats.aggregate);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}