/**
 * Represents a single sales record containing date, store information, register number,
 * sale amount, and a poison flag used to signal consumer shutdown.
 */
public class SalesItem {
    public final int dd, mm, yy;
    public final int storeId;
    public final int registerNum;
    public final double amount;
    private final boolean poison;

    /**
     * Creates a normal sales record.
     *
     * @param dd         Day (1–30)
     * @param mm         Month (1–12)
     * @param yy         Year (fixed 16)
     * @param storeId    Store ID
     * @param registerNum Register number
     * @param amount     Sale amount
     */
    public SalesItem(int dd, int mm, int yy, int storeId, int registerNum, double amount) {
        this.dd = dd;
        this.mm = mm;
        this.yy = yy;
        this.storeId = storeId;
        this.registerNum = registerNum;
        this.amount = amount;
        this.poison = false;
    }

    /**
     * Private constructor for creating poison-pill records.
     */
    private SalesItem() {
        this.dd = 0; this.mm = 0; this.yy = 0;
        this.storeId = 0; this.registerNum = 0;
        this.amount = 0.0; this.poison = true;
    }

    /**
     * Creates a poison pill record which signals a consumer to stop.
     *
     * @return Poison-pill SalesRecord
     */
    public static SalesItem poison() { return new SalesItem(); }

    /**
     * Indicates whether this record is a poison pill.
     *
     * @return true if poison pill
     */
    public boolean isPoison() { return poison; }
}
