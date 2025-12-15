package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.ITestResult;
import org.testng.annotations.*;
import pages.HomePage;
import utils.ScreenRecorderUtil;
import utils.UtilsTests;

import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Properties;

public class Base {

    // ======= Shared/static driver =======
    protected static WebDriver driver;
   public static HomePage homePage;
    private static UtilsTests utilsTests;
    public static Properties properties;
    static ChromeOptions chromeOptions;
    static FirefoxOptions firefoxOptions;

    // ======= Load properties once =======
    static {
        try {
            properties = new Properties();
            properties.load(new FileInputStream("src/test/java/config/config.properties"));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    // ======= BeforeSuite: create driver & report once =======
    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        System.out.println("Initializing Test Report...");
        // Read browser from config if you want:
        String browser = properties.getProperty("browser", "chrome");
        setUpBrowser(browser);

        driver.manage().window().maximize();
        utilsTests = new UtilsTests(driver);
      homePage = new HomePage(driver);
        utilsTests.createReport();
    }

    // ======= Create driver once =======
    public void setUpBrowser(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            case "headlesschrome":
                chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--headless");
                driver = new ChromeDriver(chromeOptions);
                break;
            case "headlessfirefox":
                firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments("--headless");
                driver = new FirefoxDriver(firefoxOptions);
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }

    // ======= BeforeMethod: start recording + go to URL =======
    @BeforeMethod(alwaysRun = true)
    public void goHome(Method method) throws Exception {
        ScreenRecorderUtil.startRecord(method.getName());
        driver.get(properties.getProperty("URL"));
        utilsTests.createTestCaseInReport(method);
    }

    // ======= AfterMethod: screenshot + status =======
    @AfterMethod(alwaysRun = true)
    public void afterMethod(Method method, ITestResult result) {
        try {
            utilsTests.takeScreenShot(method);
            ScreenRecorderUtil.stopRecord();
            utilsTests.endsOfSteps();
            utilsTests.setStatus(result);
            utilsTests.addAttachment(method);
        } catch (Exception e) {
            System.out.println("Error in afterMethod: " + e.getMessage());
        }
    }

    // ======= AfterSuite: finalize report & close driver =======
    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        if (utilsTests != null) {
            System.out.println("Finalizing Test Report...");
            utilsTests.flushReport();
        }
        if (driver != null) {
            System.out.println("Closing WebDriver...");
         //  driver.quit();
        }
    }
}
