import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for reading a list of byte-addresses from an input text file.
 */
public class AddressTraceReader {

    /**
     * Reads byte-addresses line-by-line from a text file.
     *
     * @param filePath path to the input file containing one address per line
     * @return a List of integer byte-addresses
     * @throws IOException if the file cannot be read
     */
    public static List<Integer> readAddresses(String filePath) throws IOException {
        List<Integer> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    long addr = Long.parseLong(line);
                    list.add((int) addr);
                }
            }
        }

        return list;
    }
}