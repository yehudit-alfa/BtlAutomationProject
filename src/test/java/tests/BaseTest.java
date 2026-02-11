package tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class BaseTest {

    protected WebDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest test;



    @BeforeAll
    static void setupReport() {
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));

        ExtentSparkReporter reporter =
                new ExtentSparkReporter("target/ExtentReport_" + timestamp + ".html");

        extent = new ExtentReports();
        extent.attachReporter(reporter);
    }



    @BeforeEach
    void setUp(TestInfo testInfo) {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.btl.gov.il/");

        test = extent.createTest(testInfo.getDisplayName());
    }


    @RegisterExtension
    TestWatcher watcher = new TestWatcher() {

        @Override
        public void testFailed(ExtensionContext context, Throwable cause) {
            test.fail(cause);
            takeScreenshot();
            closeDriver();
        }

        @Override
        public void testSuccessful(ExtensionContext context) {
            test.pass("הטסט עבר בהצלחה");
            closeDriver();
        }
    };

    @AfterAll
    static void closeReport() {
        extent.flush();
    }

    private void takeScreenshot() {
        try {
            File src = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            String path = "target/screenshots/"
                    + System.currentTimeMillis() + ".png";

            Files.createDirectories(new File("target/screenshots").toPath());
            Files.copy(src.toPath(), new File(path).toPath());

            test.addScreenCaptureFromPath(path);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* ========= סגירת דפדפן ========= */

    private void closeDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
