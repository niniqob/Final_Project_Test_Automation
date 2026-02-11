package Base;

import com.testautomation.utils.UiActions;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

public class BaseUiTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected boolean headless = false;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = com.testautomation.utils.DriverManager.createChromeDriver(headless);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeEach() {
        UiActions.dismissOverlaysIfPresent(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void addAttachmentsOnFailure(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {

            String className = result.getTestClass().getRealClass().getSimpleName();
            String testName = result.getName();

            saveScreenshotToFile(className, testName);
            attachScreenshotToAllure(className, testName);
            attachPageSource(className, testName);
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }


    private void saveScreenshotToFile(String className, String testName) {
        try {
            Path dir = Path.of("target", "screenshots", className);
            Files.createDirectories(dir);

            File screenshotFile = dir.resolve(testName + ".png").toFile();
            byte[] screenshotBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

            try (FileOutputStream out = new FileOutputStream(screenshotFile)) {
                out.write(screenshotBytes);
            }

        } catch (Exception e) {
            System.err.println("Screenshot save failed: " + e.getMessage());
        }
    }



    private void attachScreenshotToAllure(String className, String testName) {
        try {
            Path screenshotPath = Path.of("target", "screenshots", className, testName + ".png");

            Allure.addAttachment(
                    "Failed Screenshot: " + testName,
                    Files.newInputStream(screenshotPath)
            );

        } catch (Exception e) {
            System.err.println("Allure screenshot attach failed: " + e.getMessage());
        }
    }


    private void attachPageSource(String className, String testName) {
        try {
            Path dir = Path.of("target", "screenshots", className);
            Files.createDirectories(dir);

            Path htmlPath = dir.resolve(testName + "_page.html");
            Files.writeString(htmlPath, driver.getPageSource());

            Allure.addAttachment(
                    "Page Source: " + testName,
                    "text/html",
                    new FileInputStream(htmlPath.toFile()),
                    ".html"
            );

        } catch (Exception e) {
            System.err.println("Allure page source attach failed: " + e.getMessage());
        }
    }
}
