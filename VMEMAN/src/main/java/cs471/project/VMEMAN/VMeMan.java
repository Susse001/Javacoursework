import java.util.List;
import java.io.File;
import java.net.URL;

/**
 * Main driver for the Virtual Memory Manager (VMEMAN).
 */
public class VMeMan {
    /**
     * Program entry point.
     */
    public static void main(String[] args) throws Exception {

        String inputPath;

        if (args.length == 0) {
            // Default location if no argument is provided. Uses URL to work across operating systems.
            URL resourceUrl = VMeMan.class.getClassLoader().getResource("Part2_ProjectData.txt");
            if (resourceUrl == null) {
                    throw new IllegalArgumentException("Resource not found: Part2_ProjectData.txt");
            }
            File inputFile = new File(resourceUrl.toURI());
            inputPath = inputFile.getAbsolutePath();
        } else {
            inputPath = args[0];
        }

        List<Integer> addresses = AddressTraceReader.readAddresses(inputPath);

        int[] pageSizes  = {512, 1024, 2048};
        int[] framesList = {4, 8, 12};

        System.out.printf("%-10s %-10s %-10s %-20s%n",
                "PageSize", "Frames", "ALG", "Fault%");

        ReportWriter reportWriter = new ReportWriter("VMEMAN_Report.txt");

        try {
            for (int pageSize : pageSizes) {
                List<Integer> pages = PageConverter.convertToPages(addresses, pageSize);

                for (int frames : framesList) {

                    double fifo = FIFO.run(pages, frames);
                    double lru  = LRU.run(pages, frames);
                    double mru  = MRU.run(pages, frames);
                    double opt  = Optimal.run(pages, frames);

                    // Console + file output
                    printLine(pageSize, frames, "FIFO", fifo);
                    reportWriter.writeLine(pageSize, frames, "FIFO", fifo);

                    printLine(pageSize, frames, "LRU", lru);
                    reportWriter.writeLine(pageSize, frames, "LRU", lru);

                    printLine(pageSize, frames, "MRU", mru);
                    reportWriter.writeLine(pageSize, frames, "MRU", mru);

                    printLine(pageSize, frames, "OPT", opt);
                    reportWriter.writeLine(pageSize, frames, "OPT", opt);
                }
            }
        } finally {
            reportWriter.close();
            System.out.println("Report written to: " + reportWriter.getFilePath());
        }
    }

    /**
     * Prints formatted statistics.
     */
    private static void printLine(int pageSize, int frames, String alg, double pct) {
        System.out.printf("%-10d %-10d %-10s %-20.2f%n",
                pageSize, frames, alg, pct);
    }
}
