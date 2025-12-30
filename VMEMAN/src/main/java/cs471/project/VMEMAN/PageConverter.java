import java.util.ArrayList;
import java.util.List;

/**
 * Contains utility functions for converting raw virtual addresses
 * into page numbers based on a given page size.
 */
public class PageConverter {

    /**
     * Converts a list of byte addresses into page numbers.
     */
    public static List<Integer> convertToPages(List<Integer> addresses, int pageSize) {
        List<Integer> pages = new ArrayList<>(addresses.size());

        for (int addr : addresses) {
            pages.add(addr / pageSize);
        }

        return pages;
    }
}