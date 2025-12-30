import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Utility class to write page replacement statistics to a text file in the "reports" folder.
 */
public class ReportWriter {

    private final String filePath;
    private BufferedWriter writer;

    /**
     * Constructor initializes the output file in the "reports" folder.
     *
     * @param fileName the name of the report file (e.g., "VMEMAN_Report.txt")
     * @throws IOException if the file cannot be created or opened
     */
    public ReportWriter(String fileName) throws IOException {
        File reportsDir = new File("reports");
        if (!reportsDir.exists()) {
            boolean created = reportsDir.mkdir();
            if (!created) {
                throw new IOException("Failed to create reports directory.");
            }
        }

        this.filePath = new File(reportsDir, fileName).getAbsolutePath();
        this.writer = new BufferedWriter(new FileWriter(filePath));

        // Write the header
        writer.write(String.format("%-10s %-10s %-10s %-20s%n", "PageSize", "Frames", "ALG", "Fault%"));
    }

    /**
     * Writes a line of statistics to the file.
     *
     * @param pageSize page size in bytes
     * @param frames   number of frames
     * @param alg      algorithm name
     * @param pct      page fault percentage
     * @throws IOException if writing fails
     */
    public void writeLine(int pageSize, int frames, String alg, double pct) throws IOException {
        writer.write(String.format("%-10d %-10d %-10s %-20.2f%n", pageSize, frames, alg, pct));
    }

    /**
     * Closes the writer and flushes remaining content.
     *
     * @throws IOException if closing fails
     */
    public void close() throws IOException {
        if (writer != null) {
            writer.flush();
            writer.close();
        }
    }

    /**
     * Returns the full path of the report file.
     *
     * @return file path
     */
    public String getFilePath() {
        return filePath;
    }
}