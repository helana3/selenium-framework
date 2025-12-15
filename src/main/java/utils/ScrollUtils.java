package utils;

import base.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ScrollUtils {

    private static final int DEFAULT_TIMEOUT = 10;

    /**
     * Get JavascriptExecutor instance
     */
    private static JavascriptExecutor getJsExecutor() {
        return (JavascriptExecutor) DriverFactory.getDriver();
    }

    /**
     * Scroll to element by locator
     */
    public static void scrollToElementByLocator(By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            getJsExecutor().executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'smooth'});", element);
            LoggerUtil.info("Scrolled to element: " + locator);
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll to element: " + locator);
            throw new RuntimeException(e);
        }
    }



    /**
     * Scroll to element using Actions class
     */
    public static void scrollToElementUsingActions(By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            Actions actions = new Actions(DriverFactory.getDriver());
            actions.moveToElement(element).perform();
            LoggerUtil.info("Scrolled to element using Actions: " + locator);
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll using Actions");
            throw new RuntimeException(e);
        }
    }

    /**
     * Scroll to top of the page
     */
    public static void scrollToTop() {
        try {
            getJsExecutor().executeScript("window.scrollTo({top: 0, behavior: 'smooth'});");
            LoggerUtil.info("Scrolled to top of page");
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll to top");
            throw new RuntimeException(e);
        }
    }

    /**
     * Scroll to bottom of the page
     */
    public static void scrollToBottom() {
        try {
            getJsExecutor().executeScript("window.scrollTo({top: document.body.scrollHeight, behavior: 'smooth'});");
            LoggerUtil.info("Scrolled to bottom of page");
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll to bottom");
            throw new RuntimeException(e);
        }
    }

    /**
     * Scroll by pixel amount (positive = down, negative = up)
     */
    public static void scrollByPixels(int pixels) {
        try {
            getJsExecutor().executeScript("window.scrollBy({top: " + pixels + ", behavior: 'smooth'});");
            LoggerUtil.info("Scrolled by pixels: " + pixels);
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll by pixels");
            throw new RuntimeException(e);
        }
    }

    /**
     * Scroll down by specified pixels
     */
    public static void scrollDownByPixels(int pixels) {
        scrollByPixels(pixels);
    }

    /**
     * Scroll up by specified pixels
     */
    public static void scrollUpByPixels(int pixels) {
        scrollByPixels(-pixels);
    }

    /**
     * Scroll to specific coordinates
     */
    public static void scrollToCoordinates(int x, int y) {
        try {
            getJsExecutor().executeScript("window.scrollTo({top: " + y + ", left: " + x + ", behavior: 'smooth'});");
            LoggerUtil.info("Scrolled to coordinates: x=" + x + ", y=" + y);
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll to coordinates");
            throw new RuntimeException(e);
        }
    }



    /**
     * Scroll page down slowly (incremental scroll)
     */
    public static void scrollDownSlowly(int totalPixels, int increment) {
        try {
            int scrolled = 0;
            while (scrolled < totalPixels) {
                getJsExecutor().executeScript("window.scrollBy(0, " + increment + ");");
                scrolled += increment;
            }
            LoggerUtil.info("Scrolled down slowly: " + totalPixels + " pixels");
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll down slowly");
            throw new RuntimeException(e);
        }
    }

    /**
     * Scroll page up slowly (incremental scroll)
     */
    public static void scrollUpSlowly(int totalPixels, int increment) {
        try {
            int scrolled = 0;
            while (scrolled < totalPixels) {
                getJsExecutor().executeScript("window.scrollBy(0, -" + increment + ");");
                scrolled += increment;
            }
            LoggerUtil.info("Scrolled up slowly: " + totalPixels + " pixels");
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll up slowly");
            throw new RuntimeException(e);
        }
    }




    /**
     * Scroll horizontally by pixels
     */
    public static void scrollHorizontally(int pixels) {
        try {
            getJsExecutor().executeScript("window.scrollBy({left: " + pixels + ", behavior: 'smooth'});");
            LoggerUtil.info("Scrolled horizontally: " + pixels + " pixels");
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll horizontally");
            throw new RuntimeException(e);
        }
    }

    /**
     * Scroll element horizontally
     */
    public static void scrollElementHorizontally(By locator, int pixels) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            getJsExecutor().executeScript("arguments[0].scrollLeft += " + pixels + ";", element);
            LoggerUtil.info("Scrolled element horizontally: " + pixels + " pixels");
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll element horizontally");
            throw new RuntimeException(e);
        }
    }

    /**
     * Scroll inside a specific element (vertical)
     */
    public static void scrollInsideElement(By locator, int pixels) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            getJsExecutor().executeScript("arguments[0].scrollTop += " + pixels + ";", element);
            LoggerUtil.info("Scrolled inside element: " + pixels + " pixels");
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll inside element");
            throw new RuntimeException(e);
        }
    }

    /**
     * Scroll to bottom of a specific element
     */
    public static void scrollToBottomOfElement(By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            getJsExecutor().executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", element);
            LoggerUtil.info("Scrolled to bottom of element");
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll to bottom of element");
            throw new RuntimeException(e);
        }
    }

    /**
     * Get current vertical scroll position
     */
    public static long getScrollPosition() {
        try {
            long position = (Long) getJsExecutor().executeScript("return window.pageYOffset;");
            LoggerUtil.info("Current scroll position: " + position);
            return position;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get scroll position");
            throw new RuntimeException(e);
        }
    }

    /**
     * Get current horizontal scroll position
     */
    public static long getHorizontalScrollPosition() {
        try {
            long position = (Long) getJsExecutor().executeScript("return window.pageXOffset;");
            LoggerUtil.info("Current horizontal scroll position: " + position);
            return position;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get horizontal scroll position");
            throw new RuntimeException(e);
        }
    }





    /**
     * Get page height
     */
    public static long getPageHeight() {
        try {
            long height = (Long) getJsExecutor().executeScript("return document.body.scrollHeight;");
            LoggerUtil.info("Page height: " + height);
            return height;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get page height");
            throw new RuntimeException(e);
        }
    }



    /**
     * Scroll to middle of the page
     */
    public static void scrollToMiddle() {
        try {
            getJsExecutor().executeScript("window.scrollTo({top: document.body.scrollHeight / 2, behavior: 'smooth'});");
            LoggerUtil.info("Scrolled to middle of page");
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll to middle");
            throw new RuntimeException(e);
        }
    }

    /**
     * Scroll by percentage of page height (0-100)
     */
    public static void scrollByPercentage(int percentage) {
        try {
            if (percentage < 0 || percentage > 100) {
                throw new IllegalArgumentException("Percentage must be between 0 and 100");
            }

            getJsExecutor().executeScript(
                    "window.scrollTo({top: (document.body.scrollHeight * " + percentage + " / 100), behavior: 'smooth'});"
            );
            LoggerUtil.info("Scrolled to " + percentage + "% of page");
        } catch (Exception e) {
            LoggerUtil.error("Failed to scroll by percentage");
            throw new RuntimeException(e);
        }
    }

    /**
     * Highlight element by scrolling to it
     */
    public static void highlightAndScrollToElement(By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));

            // Scroll to element
            getJsExecutor().executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'smooth'});", element);

            // Highlight element
            getJsExecutor().executeScript(
                    "arguments[0].style.border='3px solid red'; " +
                            "arguments[0].style.backgroundColor='yellow';",
                    element
            );

            // Remove highlight
            getJsExecutor().executeScript(
                    "arguments[0].style.border=''; " +
                            "arguments[0].style.backgroundColor='';",
                    element
            );

            LoggerUtil.info("Highlighted and scrolled to element");
        } catch (Exception e) {
            LoggerUtil.error("Failed to highlight and scroll to element");
            throw new RuntimeException(e);
        }
    }
}