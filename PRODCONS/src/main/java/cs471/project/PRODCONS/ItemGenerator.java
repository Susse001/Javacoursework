import java.util.concurrent.ThreadLocalRandom;

/**
 * Generates random SalesItem instances for a given store.
 */
public class ItemGenerator {

    /**
     * Generates a new SalesItem with randomized fields.
     *
     * @param storeId Store ID assigned to the producer
     * @return A randomly generated SalesItem
     */
    public static SalesItem generate(int storeId) {
        ThreadLocalRandom r = ThreadLocalRandom.current();

        int dd = r.nextInt(1, 31);
        int mm = r.nextInt(1, 13);
        int yy = 16;
        int register = r.nextInt(1, 7);
        double amount = r.nextDouble(0.50, 999.99);

        return new SalesItem(dd, mm, yy, storeId, register, amount);
    }
}
