package utils;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;
import net.masterthought.cucumber.presentation.PresentationMode;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

public class ReportGenerator {

    private static final String REPORT_DIR  = "target/cucumber-reports";
    private static final String JSON_PATH   = REPORT_DIR + "/cucumber.json";
    private static final String HTML_PATH   = REPORT_DIR + "/cucumber-html-reports/overview-features.html";
    private static final String PDF_PATH    = REPORT_DIR + "/test-report.pdf";

    public static void generatePDFReport() {
        generateMasterthoughtReport();
        convertHtmlToPdf(HTML_PATH, PDF_PATH);
    }

    private static void generateMasterthoughtReport() {
        File jsonFile = new File(JSON_PATH);
        if (!jsonFile.exists()) {
            System.out.println("[ReportGenerator] cucumber.json not found, skipping PDF generation.");
            return;
        }

        List<String> jsonFiles = new ArrayList<>();
        jsonFiles.add(jsonFile.getAbsolutePath());

        Configuration config = new Configuration(new File(REPORT_DIR), "JTKLearn Automation");
        config.addPresentationModes(PresentationMode.EXPAND_ALL_STEPS);
        config.setBuildNumber("1.0");

        ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, config);
        reportBuilder.generateReports();
        System.out.println("[ReportGenerator] Enhanced HTML report generated.");
    }

    private static void convertHtmlToPdf(String htmlPath, String pdfPath) {
        File htmlFile = new File(htmlPath);
        if (!htmlFile.exists()) {
            System.out.println("[ReportGenerator] HTML report not found, skipping PDF generation.");
            return;
        }

        try (OutputStream os = new FileOutputStream(pdfPath)) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.withUri("file://" + htmlFile.getAbsolutePath());
            builder.toStream(os);
            builder.run();
            System.out.println("[ReportGenerator] PDF report generated: " + pdfPath);
        } catch (Exception e) {
            System.err.println("[ReportGenerator] Failed to generate PDF: " + e.getMessage());
        }
    }
}
