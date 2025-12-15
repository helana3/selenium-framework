package utils;
import base.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;


public class WaitUtils {

    private static final int DEFAULT_TIMEOUT = 10;

    /**
     * Wait for element to be visible
     */
    public static WebElement waitForElementVisible(By locator) {
        return waitForElementVisible(locator, DEFAULT_TIMEOUT);
    }

    /**
     * Wait for element to be visible with custom timeout
     */
    public static WebElement waitForElementVisible(By locator, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            LoggerUtil.info("Element is visible: " + locator);
            return element;
        } catch (Exception e) {
            LoggerUtil.error("Element not visible within timeout: " + locator);
            throw new RuntimeException(e);
        }
    }

    /**
     * Wait for element to be present in DOM
     */
    public static WebElement waitForElementPresent(By locator) {
        return waitForElementPresent(locator, DEFAULT_TIMEOUT);
    }

    /**
     * Wait for element to be present in DOM with custom timeout
     */
    public static WebElement waitForElementPresent(By locator, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            LoggerUtil.info("Element is present in DOM: " + locator);
            return element;
        } catch (Exception e) {
            LoggerUtil.error("Element not present within timeout: " + locator);
            throw new RuntimeException(e);
        }
    }

    /**
     * Wait for element to be clickable
     */
    public static WebElement waitForElementClickable(By locator) {
        return waitForElementClickable(locator, DEFAULT_TIMEOUT);
    }

    /**
     * Wait for element to be clickable with custom timeout
     */
    public static WebElement waitForElementClickable(By locator, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            LoggerUtil.info("Element is clickable: " + locator);
            return element;
        } catch (Exception e) {
            LoggerUtil.error("Element not clickable within timeout: " + locator);
            throw new RuntimeException(e);
        }
    }

    /**
     * Wait for element to be invisible
     */
    public static boolean waitForElementInvisible(By locator) {
        return waitForElementInvisible(locator, DEFAULT_TIMEOUT);
    }

    /**
     * Wait for element to be invisible with custom timeout
     */
    public static boolean waitForElementInvisible(By locator, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            boolean invisible = wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
            LoggerUtil.info("Element is invisible: " + locator);
            return invisible;
        } catch (Exception e) {
            LoggerUtil.error("Element still visible after timeout: " + locator);
            throw new RuntimeException(e);
        }
    }

    /**
     * Wait for all elements to be visible
     */
    public static List<WebElement> waitForAllElementsVisible(By locator) {
        return waitForAllElementsVisible(locator, DEFAULT_TIMEOUT);
    }

    /**
     * Wait for all elements to be visible with custom timeout
     */
    public static List<WebElement> waitForAllElementsVisible(By locator, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
            LoggerUtil.info("All elements are visible: " + locator + " (Count: " + elements.size() + ")");
            return elements;
        } catch (Exception e) {
            LoggerUtil.error("Not all elements visible within timeout: " + locator);
            throw new RuntimeException(e);
        }
    }

    /**
     * Wait for all elements to be present in DOM
     */
    public static List<WebElement> waitForAllElementsPresent(By locator) {
        return waitForAllElementsPresent(locator, DEFAULT_TIMEOUT);
    }

    /**
     * Wait for all elements to be present with custom timeout
     */
    public static List<WebElement> waitForAllElementsPresent(By locator, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            List<WebElement> elements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
            LoggerUtil.info("All elements are present: " + locator + " (Count: " + elements.size() + ")");
            return elements;
        } catch (Exception e) {
            LoggerUtil.error("Not all elements present within timeout: " + locator);
            throw new RuntimeException(e);
        }
    }

    /**
     * Wait for text to be present in element
     */
    public static boolean waitForTextPresent(By locator, String text) {
        return waitForTextPresent(locator, text, DEFAULT_TIMEOUT);
    }

    /**
     * Wait for text to be present in element with custom timeout
     */
    public static boolean waitForTextPresent(By locator, String text, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            boolean present = wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
            LoggerUtil.info("Text '" + text + "' is present in element: " + locator);
            return present;
        } catch (Exception e) {
            LoggerUtil.error("Text '" + text + "' not present within timeout: " + locator);
            throw new RuntimeException(e);
        }
    }

    /**
     * Wait for text to be present in element value attribute
     */
    public static boolean waitForTextInValue(By locator, String text) {
        return waitForTextInValue(locator, text, DEFAULT_TIMEOUT);
    }

    /**
     * Wait for text to be present in element value with custom timeout
     */
    public static boolean waitForTextInValue(By locator, String text, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            boolean present = wait.until(ExpectedConditions.textToBePresentInElementValue(locator, text));
            LoggerUtil.info("Text '" + text + "' is present in element value: " + locator);
            return present;
        } catch (Exception e) {
            LoggerUtil.error("Text '" + text + "' not present in value within timeout: " + locator);
            throw new RuntimeException(e);
        }
    }

    /**
     * Wait for attribute to contain specific value
     */
    public static boolean waitForAttributeContains(By locator, String attribute, String value) {
        return waitForAttributeContains(locator, attribute, value, DEFAULT_TIMEOUT);
    }

    /**
     * Wait for attribute to contain specific value with custom timeout
     */
    public static boolean waitForAttributeContains(By locator, String attribute, String value, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            boolean contains = wait.until(ExpectedConditions.attributeContains(locator, attribute, value));
            LoggerUtil.info("Attribute '" + attribute + "' contains '" + value + "': " + locator);
            return contains;
        } catch (Exception e) {
            LoggerUtil.error("Attribute '" + attribute + "' doesn't contain '" + value + "' within timeout");
            throw new RuntimeException(e);
        }
    }



    /**
     * Wait for element to be selected
     */
    public static boolean waitForElementSelected(By locator) {
        return waitForElementSelected(locator, DEFAULT_TIMEOUT);
    }

    /**
     * Wait for element to be selected with custom timeout
     */
    public static boolean waitForElementSelected(By locator, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            boolean selected = wait.until(ExpectedConditions.elementToBeSelected(locator));
            LoggerUtil.info("Element is selected: " + locator);
            return selected;
        } catch (Exception e) {
            LoggerUtil.error("Element not selected within timeout: " + locator);
            throw new RuntimeException(e);
        }
    }

    /**
     * Wait for URL to contain specific text
     */
    public static boolean waitForUrlContains(String urlFragment) {
        return waitForUrlContains(urlFragment, DEFAULT_TIMEOUT);
    }

    /**
     * Wait for URL to contain specific text with custom timeout
     */
    public static boolean waitForUrlContains(String urlFragment, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            boolean contains = wait.until(ExpectedConditions.urlContains(urlFragment));
            LoggerUtil.info("URL contains: " + urlFragment);
            return contains;
        } catch (Exception e) {
            LoggerUtil.error("URL doesn't contain '" + urlFragment + "' within timeout");
            throw new RuntimeException(e);
        }
    }

    /**
     * Wait for URL to be specific value
     */
    public static boolean waitForUrlToBe(String url) {
        return waitForUrlToBe(url, DEFAULT_TIMEOUT);
    }

    /**
     * Wait for URL to be specific value with custom timeout
     */
    public static boolean waitForUrlToBe(String url, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            boolean equals = wait.until(ExpectedConditions.urlToBe(url));
            LoggerUtil.info("URL is: " + url);
            return equals;
        } catch (Exception e) {
            LoggerUtil.error("URL is not '" + url + "' within timeout");
            throw new RuntimeException(e);
        }
    }

    /**
     * Wait for title to contain specific text
     */
    public static boolean waitForTitleContains(String title) {
        return waitForTitleContains(title, DEFAULT_TIMEOUT);
    }

    /**
     * Wait for title to contain specific text with custom timeout
     */
    public static boolean waitForTitleContains(String title, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            boolean contains = wait.until(ExpectedConditions.titleContains(title));
            LoggerUtil.info("Title contains: " + title);
            return contains;
        } catch (Exception e) {
            LoggerUtil.error("Title doesn't contain '" + title + "' within timeout");
            throw new RuntimeException(e);
        }
    }

    /**
     * Wait for title to be specific value
     */
    public static boolean waitForTitleToBe(String title) {
        return waitForTitleToBe(title, DEFAULT_TIMEOUT);
    }

    /**
     * Wait for title to be specific value with custom timeout
     */
    public static boolean waitForTitleToBe(String title, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            boolean equals = wait.until(ExpectedConditions.titleIs(title));
            LoggerUtil.info("Title is: " + title);
            return equals;
        } catch (Exception e) {
            LoggerUtil.error("Title is not '" + title + "' within timeout");
            throw new RuntimeException(e);
        }
    }

    /**
     * Wait for alert to be present
     */
    public static void waitForAlert() {
        waitForAlert(DEFAULT_TIMEOUT);
    }

    /**
     * Wait for alert to be present with custom timeout
     */
    public static void waitForAlert(int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            wait.until(ExpectedConditions.alertIsPresent());
            LoggerUtil.info("Alert is present");
        } catch (Exception e) {
            LoggerUtil.error("Alert not present within timeout");
            throw new RuntimeException(e);
        }
    }

    /**
     * Wait for frame to be available and switch to it
     */
    public static void waitForFrameAndSwitch(By locator) {
        waitForFrameAndSwitch(locator, DEFAULT_TIMEOUT);
    }

    /**
     * Wait for frame to be available and switch with custom timeout
     */
    public static void waitForFrameAndSwitch(By locator, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
            LoggerUtil.info("Switched to frame: " + locator);
        } catch (Exception e) {
            LoggerUtil.error("Frame not available within timeout: " + locator);
            throw new RuntimeException(e);
        }
    }

    /**
     * Wait for number of windows to be
     */
    public static boolean waitForNumberOfWindows(int numberOfWindows) {
        return waitForNumberOfWindows(numberOfWindows, DEFAULT_TIMEOUT);
    }

    /**
     * Wait for number of windows with custom timeout
     */
    public static boolean waitForNumberOfWindows(int numberOfWindows, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            boolean result = wait.until(ExpectedConditions.numberOfWindowsToBe(numberOfWindows));
            LoggerUtil.info("Number of windows is: " + numberOfWindows);
            return result;
        } catch (Exception e) {
            LoggerUtil.error("Number of windows is not " + numberOfWindows + " within timeout");
            throw new RuntimeException(e);
        }
    }




    /**
     * Wait for page to load completely
     */
    public static void waitForPageLoad() {
        waitForPageLoad(DEFAULT_TIMEOUT);
    }

    /**
     * Wait for page to load completely with custom timeout
     */
    public static void waitForPageLoad(int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            wait.until((ExpectedCondition<Boolean>) driver ->
                    ((org.openqa.selenium.JavascriptExecutor) driver)
                            .executeScript("return document.readyState").equals("complete")
            );
            LoggerUtil.info("Page loaded completely");
        } catch (Exception e) {
            LoggerUtil.error("Page did not load completely within timeout");
            throw new RuntimeException(e);
        }
    }




    /**
     * Wait for element to disappear from DOM
     */
    public static void waitForElementToDisappear(By locator) {
        waitForElementToDisappear(locator, DEFAULT_TIMEOUT);
    }

    /**
     * Wait for element to disappear with custom timeout
     */
    public static void waitForElementToDisappear(By locator, int timeoutInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            wait.until((ExpectedCondition<Boolean>) driver ->
                    driver.findElements(locator).isEmpty()
            );
            LoggerUtil.info("Element disappeared from DOM: " + locator);
        } catch (Exception e) {
            LoggerUtil.error("Element did not disappear within timeout: " + locator);
            throw new RuntimeException(e);
        }
    }
}