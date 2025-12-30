import java.io.File;
import java.io.FileOutputStream;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Image;
import com.lowagie.text.pdf.PdfWriter;

import org.jfree.chart.JFreeChart;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.data.category.DefaultCategoryDataset;

/**
 * Generates ONE multi-page PDF containing results for all 18 runs.
 * Each run has:
 *  - parameter set (p, c, b)
 *  - runtime
 *  - global statistics
 *  - store totals + month totals
 *  - chart image
 */
public class PDFReportGenerator {

    /** Holds one run's report data */
    public static class RunResult {
        public int p, c, b;
        public long runTimeMs;
        public GlobalStats stats;

        public RunResult(int p, int c, int b, long runTimeMs, GlobalStats stats) {
            this.p = p;
            this.c = c;
            this.b = b;
            this.runTimeMs = runTimeMs;
            this.stats = stats;
        }
    }

    /** List of all run results */
    private final List<RunResult> allRuns = new ArrayList<>();

    /** Add results from a run */
    public void addRun(int p, int c, int b, long runTimeMs, GlobalStats stats) {
        allRuns.add(new RunResult(p, c, b, runTimeMs, stats));
    }

    /** Creates a bar chart of store totals */
    private static JFreeChart buildChart(Map<Integer, Double> storeTotals) {
        DefaultCategoryDataset data = new DefaultCategoryDataset();

        for (Map.Entry<Integer, Double> e : storeTotals.entrySet()) {
            data.addValue(e.getValue(), "Store", "Store " + e.getKey());
        }

        return ChartFactory.createBarChart(
                "Store-Wide Sales Totals",
                "Store ID",
                "Total Sales",
                data
        );
    }

    /** Saves a PNG chart and returns filename */
    private static String saveChart(JFreeChart chart, int runIndex) throws Exception {
        String file = "reports/chart_run_" + runIndex + ".png";
        ChartUtils.saveChartAsPNG(new java.io.File(file), chart, 650, 450);
        return file;
    }

    /** Writes the final multi-page PDF */
    public void writePDF(String filename) {
        try {
            File reportsDir = new File("reports");
            if (!reportsDir.exists()) {
                reportsDir.mkdir();
            }

            // Cross-platform path
            File outputFile = new File(reportsDir, filename);
            filename = outputFile.getAbsolutePath();


            Document doc = new Document();
            PdfWriter.getInstance(doc, new FileOutputStream(filename));
            doc.open();

            doc.add(new Paragraph("Sales Simulation Report"));
            doc.add(new Paragraph("=================================="));
            doc.add(new Paragraph("\n"));

            int runIndex = 1;
            for (RunResult run : allRuns) {

                // Page header
                doc.add(new Paragraph("Run " + runIndex));
                doc.add(new Paragraph("----------------------------------"));
                doc.add(new Paragraph(String.format("Producers: %d", run.p)));
                doc.add(new Paragraph(String.format("Consumers: %d", run.c)));
                doc.add(new Paragraph(String.format("Buffer Size: %d", run.b)));
                doc.add(new Paragraph(String.format("Runtime: %.3f seconds",
                        run.runTimeMs / 1000.0)));
                doc.add(new Paragraph("\n"));

                // Global totals
                doc.add(new Paragraph("Aggregate Sales: " +
                        String.format("%.2f", run.stats.getAggregateTotal())));

                doc.add(new Paragraph("\nStore-Wide Totals:"));
                for (var e : run.stats.getStoreTotals().entrySet()) {
                    doc.add(new Paragraph(String.format("Store %d → %.2f",
                            e.getKey(), e.getValue())));
                }

                doc.add(new Paragraph("\nMonth-Wise Totals:"));
                for (var e : run.stats.getMonthTotals().entrySet()) {
                    doc.add(new Paragraph(String.format("Month %d → %.2f",
                            e.getKey(), e.getValue())));
                }

                doc.add(new Paragraph("\n"));

                // Chart
                JFreeChart chart = buildChart(run.stats.getStoreTotals());
                String path = saveChart(chart, runIndex);
                Image chartImage = Image.getInstance(path);
                chartImage.scaleToFit(500, 350);
                doc.add(chartImage);

                // Add page break except last page
                if (runIndex < allRuns.size()) {
                    doc.newPage();
                }

                runIndex++;
            }

            doc.close();
            System.out.println("Multi-page PDF written: " + filename);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
