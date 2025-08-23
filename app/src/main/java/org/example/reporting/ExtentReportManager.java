package org.example.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager {
    private static ExtentReports extent;
    private static ExtentSparkReporter sparkReporter;

    public static ExtentReports getReportInstance() {
        if (extent == null) {
            sparkReporter = new ExtentSparkReporter("test-output/ExtentReport.html");
            sparkReporter.config().setTheme(Theme.DARK);
            sparkReporter.config().setDocumentTitle("Automation Test Report");
            sparkReporter.config().setReportName("Regression Suite");
            sparkReporter.config().setTimelineEnabled(true); // Enable timeline view
            sparkReporter.config().setEncoding("UTF-8"); // Fix chart rendering issues
            sparkReporter.config().setCss(".badge-primary{background-color:#00bcd4}"); // Custom styling

            // // ✅ Force custom colors
            // sparkReporter.config().setCss(
            //         ".badge-success { background-color: green !important; } " + // Pass → Green
            //                 ".badge-danger { background-color: red !important; } " + // Fail → Red
            //                 ".badge-warning { background-color: orange !important; } " // Skip → Orange
            // );

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            // ✅ Add System Information
            extent.setSystemInfo("Screenshots Layout", "Horizontal");
            extent.setSystemInfo("Author", "Rajiv");
            extent.setSystemInfo("Device", "Desktop");
            extent.setSystemInfo("OS Name", System.getProperty("os.name"));
            extent.setSystemInfo("OS Version", System.getProperty("os.version"));
            extent.setSystemInfo("User", System.getProperty("user.name"));
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Execution Mode", "Headless = false"); // Example extra menu

        }
        return extent;
    }
}