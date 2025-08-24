package org.example;

import java.io.File;
import java.lang.reflect.Method;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.example.reporting.ExtentReportManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
    public static final String captureResult = null;
    static ExtentReports extent;
    static ExtentTest test;
    static String Methodname = "";
    protected static WebDriver driver;
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

    @BeforeSuite(alwaysRun = true)
    public void setupReport() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        extent = ExtentReportManager.getReportInstance();
    }

    @BeforeMethod
    public void startTest(Method method) {
        test = extent.createTest(method.getName())
                .assignAuthor("Rajiv");

        Test testAnnotation = method.getAnnotation(Test.class);
        if (testAnnotation != null) {
            String[] groups = testAnnotation.groups();
            if (groups.length > 0) {
                test.assignCategory(groups);
            }
        }

        Methodname = method.getName();
        test.info(Methodname + " test Case started... ");
    }

    @AfterMethod
    public void captureResult(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.fail("Failed: " + result.getName() + "\n" + result.getThrowable());
            try {
                String screenshotPath = takeScreenshot(result.getName());
                test.fail("Screenshot for " + result.getName(),
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            } catch (Exception e) {
                test.warning("Screenshot capture failed: " + e.getMessage());
            }
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test passed: " + result.getName());
        } else if (result.getStatus() == ITestResult.SKIP) {
            String reason = (result.getThrowable() != null)
                    ? result.getThrowable().getMessage()
                    : "Test skipped without exception";

            test.skip("Test Skipped: " + result.getName() + " → " + reason);
        }
        test.info(Methodname + " test Case Ends... ");
    }

    public static String takeScreenshot(String testName) throws Exception {
        if (driver != null) {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // Folder inside test-output/screenshots/
            String folderPath = "test-output/screenshots/";
            File destFile = new File(folderPath + testName + "_" + System.currentTimeMillis() + ".png");

            // Create folder if missing
            destFile.getParentFile().mkdirs();

            // Copy file
            FileUtils.copyFile(src, destFile);

            // ✅ Return relative path (not absolute)
            return "./screenshots/" + destFile.getName();
        } else {
            throw new Exception("WebDriver instance was null. Cannot take screenshot.");
        }
    }

    public String readJSONOuter(String FilePath, String KeyName0) {
        String title = "";
        try {
            // Load JSON file
            ObjectMapper mapper = new ObjectMapper();
            JsonNode rootNode = mapper.readTree(new File(FilePath));

            // Navigate to "RecordForm" -> "Title"
            title = rootNode.get(KeyName0).asText();

            // Print the Title value
            System.out.println("Title: " + title);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return title;
    }

    public String readJSONInner(String FilePath, String KeyName0, String KeyName1) {
        String title = "";
        try {
            // Load JSON file
            ObjectMapper mapper = new ObjectMapper();
            JsonNode rootNode = mapper.readTree(new File(FilePath));

            // Navigate to "RecordForm" -> "Title"
            title = rootNode.get(KeyName0).get(KeyName1).asText();

            // Print the Title value
            System.out.println("Title: " + title);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return title;
    }

    @AfterSuite(alwaysRun = true)
    public void tearDownReport() {
        extent.flush();
        driver.close();
        driver.quit();
    }

}
