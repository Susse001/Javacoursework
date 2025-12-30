import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Runs all 18 required simulations (p=2/5/10, c=2/5/10, b=3/10),
 * printing global statistics and timing for each run.
 */
public class ProdCons {
    /**
     * Main simulation driver.
     *
     * @param args Unused command-line arguments
     * @throws Exception In case threads are interrupted
     */
    public static void main(String[] args) throws Exception {

        int[] Ps = {2, 5, 10};
        int[] Cs = {2, 5, 10};
        int[] Bs = {3, 10};

        PDFReportGenerator pdfBuilder = new PDFReportGenerator();

        for (int p : Ps) {
            for (int c : Cs) {
                for (int b : Bs) {

                    System.out.printf("\n=== RUN: p=%d c=%d b=%d ===\n", p, c, b);

                    BlockingQueue<SalesItem> queue = new ArrayBlockingQueue<>(b);
                    AtomicInteger produced = new AtomicInteger(0);
                    GlobalStats global = new GlobalStats(p);

                    long start = System.currentTimeMillis();

                    // Start consumers
                    List<Consumer> consumers = new ArrayList<>();
                    for (int i = 1; i <= c; i++) {
                        Consumer cons = new Consumer(i, queue, p, global);
                        consumers.add(cons);
                        cons.start();
                    }

                    // Start producers
                    List<Producer> producers = new ArrayList<>();
                    for (int i = 1; i <= p; i++) {
                        Producer prod = new Producer(i, queue, produced);
                        producers.add(prod);
                        prod.start();
                    }

                    // Wait for producers
                    for (Producer prod : producers)
                        prod.join();

                    // Insert poison pills
                    for (int i = 0; i < c; i++)
                        queue.put(SalesItem.poison());

                    // Wait for consumers
                    for (Consumer cons : consumers)
                        cons.join();

                    long end = System.currentTimeMillis();

                    global.print();

                    pdfBuilder.addRun(p, c, b, (end - start), global);

                    System.out.printf("Run time: %.3f seconds%n",
                            (end - start) / 1000.0);
                }
            }
        }
        pdfBuilder.writePDF("AllRuns_Report.pdf");
    }
}