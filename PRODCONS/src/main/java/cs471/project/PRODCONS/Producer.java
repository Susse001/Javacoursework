import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Producer thread responsible for generating sales records for a single store and
 * placing them into the shared BlockingQueue.
 */
public class Producer extends Thread {
    private final int storeId;
    private final BlockingQueue<SalesItem> queue;
    private final AtomicInteger totalProduced;

    /**
     * Creates a new Producer.
     *
     * @param storeId       Store ID assigned to this producer
     * @param queue         Shared queue for inserting records
     * @param totalProduced Shared atomic counter tracking global number of generated records
     */
    public Producer(int storeId, BlockingQueue<SalesItem> queue, AtomicInteger totalProduced) {
        this.storeId = storeId;
        this.queue = queue;
        this.totalProduced = totalProduced;
        setName("Producer-" + storeId);
    }

    /**
     * Continuously generates records until the global total reaches 1000.
     */
    @Override
    public void run() {
        try {
            while (true) {
                int idx = totalProduced.getAndIncrement();
                if (idx >= 1000)
                    break;

                SalesItem item = ItemGenerator.generate(storeId);
                queue.put(item);

                int sleepMs = ThreadLocalRandom.current().nextInt(5, 41);
                Thread.sleep(sleepMs);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}