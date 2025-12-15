package base;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public final class DriverFactory {

        private DriverFactory() {}

        private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

        public static WebDriver getDriver() {
            return driver.get();
        }

        public static void setDriver(WebDriver webDriver) {
            driver.set(webDriver);
        }









//    public static WebDriver createDriver() {
//        String browser = ConfigReader.get("browser");
//        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless"));
//        boolean remote = Boolean.parseBoolean(ConfigReader.get("remote"));
//
//        if (remote) {
//            String remoteUrl = ConfigReader.get("remote.url");
//            try {
//                ChromeOptions options = new ChromeOptions();
//                options.setHeadless(headless);
//                options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
//                return new RemoteWebDriver(new URL(remoteUrl), options);
//
//            } catch (MalformedURLException e) {
//                throw new RuntimeException("Invalid remote URL", e);
//            }
//        }
//
//        switch (browser.toLowerCase()) {
//            case "firefox":
//                WebDriverManager.firefoxdriver().setup();
//                FirefoxOptions fo = new FirefoxOptions();
//                if (headless) fo.addArguments("-headless");
//                fo.setPageLoadStrategy(PageLoadStrategy.NORMAL);
//                FirefoxDriver fDriver = new FirefoxDriver(fo);
//                fDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("implicit.wait", 5)));
//                return fDriver;
//            case "chrome":
//            default:
//                WebDriverManager.chromedriver().setup();
//                ChromeOptions co = new ChromeOptions();
//                if (headless) co.addArguments("--headless=new", "--window-size=1920,1080");
//                co.setPageLoadStrategy(PageLoadStrategy.NORMAL);
//                ChromeDriver cDriver = new ChromeDriver(co);
//                cDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("implicit.wait", 5)));
//                return cDriver;
//
//    }

  }

