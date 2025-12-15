package base;
import org.openqa.selenium.WebDriver;

public final class DriverManager {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void setDriver(WebDriver webDriver) {
        driver.set(webDriver);
    }

    public static void quitDriver() {
        WebDriver drv = driver.get();
        if (drv != null) {
            try {
                drv.quit();
            } catch (Exception e) {
                // log if needed
            } finally {
                driver.remove();
            }
        }
    }
}

