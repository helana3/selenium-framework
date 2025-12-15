package utils;

import base.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class FrameUtils {
    public static WebDriverWait wait;
    private static final int DEFAULT_TIMEOUT = 10;

    /**
     * Switch to frame by index
     */
    public static void switchToFrameByIndex(int index) {
        try {
            wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(index));
            LoggerUtil.info("Switched to frame by index: " + index);
        } catch (Exception e) {
            LoggerUtil.error("Failed to switch to frame by index: " + index);
            throw new RuntimeException(e);
        }
    }

    /**
     * Switch to frame by name or ID
     */
    public static void switchToFrameByNameOrId(String nameOrId) {
        try {
            wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(nameOrId));
            LoggerUtil.info("Switched to frame by name/ID: " + nameOrId);
        } catch (Exception e) {
            LoggerUtil.error("Failed to switch to frame by name/ID: " + nameOrId);
            throw new RuntimeException(e);
        }
    }

    /**
     * Switch to frame by locator
     */
    public static void switchToFrameByLocator(By locator) {
        try {
            wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
            LoggerUtil.info("Switched to frame by locator: " + locator);
        } catch (Exception e) {
            LoggerUtil.error("Failed to switch to frame by locator: " + locator);
            throw new RuntimeException(e);
        }
    }

    /**
     * Switch to frame by WebElement
     */
    public static void switchToFrameByElement(WebElement frameElement) {
        try {
            wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameElement));
            LoggerUtil.info("Switched to frame by WebElement");
        } catch (Exception e) {
            LoggerUtil.error("Failed to switch to frame by WebElement");
            throw new RuntimeException(e);
        }
    }

    /**
     * Switch to frame with custom timeout
     */
    public static void switchToFrameByLocatorWithTimeout(By locator, int timeoutInSeconds) {
        try {
            wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(timeoutInSeconds));
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
            LoggerUtil.info("Switched to frame by locator with timeout: " + timeoutInSeconds + "s");
        } catch (Exception e) {
            LoggerUtil.error("Failed to switch to frame by locator with custom timeout");
            throw new RuntimeException(e);
        }
    }

    /**
     * Switch to default content (exit all frames)
     */
    public static void switchToDefaultContent() {
        try {
            DriverFactory.getDriver().switchTo().defaultContent();
            LoggerUtil.info("Switched to default content (exited all frames)");
        } catch (Exception e) {
            LoggerUtil.error("Failed to switch to default content");
            throw new RuntimeException(e);
        }
    }

    /**
     * Switch to parent frame
     */
    public static void switchToParentFrame() {
        try {
            DriverFactory.getDriver().switchTo().parentFrame();
            LoggerUtil.info("Switched to parent frame");
        } catch (Exception e) {
            LoggerUtil.error("Failed to switch to parent frame");
            throw new RuntimeException(e);
        }
    }

    /**
     * Check if frame is available by locator
     */
    public static boolean isFrameAvailable(By locator) {
        try {
            wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(5));
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
            switchToDefaultContent(); // Switch back after checking
            LoggerUtil.info("Frame is available: " + locator);
            return true;
        } catch (Exception e) {
            LoggerUtil.warn("Frame is not available: " + locator);
            return false;
        }
    }

    /**
     * Check if frame is available by name or ID
     */
    public static boolean isFrameAvailable(String nameOrId) {
        try {
            wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(5));
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(nameOrId));
            switchToDefaultContent(); // Switch back after checking
            LoggerUtil.info("Frame is available: " + nameOrId);
            return true;
        } catch (Exception e) {
            LoggerUtil.warn("Frame is not available: " + nameOrId);
            return false;
        }
    }

    /**
     * Get total number of frames on page
     */
    public static int getFrameCount() {
        try {
            List<WebElement> frames = DriverFactory.getDriver().findElements(By.tagName("iframe"));
            int count = frames.size();
            LoggerUtil.info("Total frames on page: " + count);
            return count;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get frame count");
            throw new RuntimeException(e);
        }
    }

    /**
     * Get all frame names on page
     */
    public static List<String> getAllFrameNames() {
        try {
            List<WebElement> frames = DriverFactory.getDriver().findElements(By.tagName("iframe"));
            List<String> frameNames = frames.stream()
                    .map(frame -> frame.getAttribute("name"))
                    .filter(name -> name != null && !name.isEmpty())
                    .toList();
            LoggerUtil.info("Frame names: " + frameNames);
            return frameNames;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get frame names");
            throw new RuntimeException(e);
        }
    }

    /**
     * Get all frame IDs on page
     */
    public static List<String> getAllFrameIds() {
        try {
            List<WebElement> frames = DriverFactory.getDriver().findElements(By.tagName("iframe"));
            List<String> frameIds = frames.stream()
                    .map(frame -> frame.getAttribute("id"))
                    .filter(id -> id != null && !id.isEmpty())
                    .toList();
            LoggerUtil.info("Frame IDs: " + frameIds);
            return frameIds;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get frame IDs");
            throw new RuntimeException(e);
        }
    }

    /**
     * Switch to frame and perform action, then switch back
     */
    public static void performActionInFrame(By frameLocator, Runnable action) {
        try {
            switchToFrameByLocator(frameLocator);
            action.run();
            switchToDefaultContent();
            LoggerUtil.info("Performed action in frame and switched back to default content");
        } catch (Exception e) {
            LoggerUtil.error("Failed to perform action in frame");
            switchToDefaultContent(); // Ensure we switch back even on failure
            throw new RuntimeException(e);
        }
    }

    /**
     * Switch to frame by name and perform action, then switch back
     */
    public static void performActionInFrame(String frameNameOrId, Runnable action) {
        try {
            switchToFrameByNameOrId(frameNameOrId);
            action.run();
            switchToDefaultContent();
            LoggerUtil.info("Performed action in frame '" + frameNameOrId + "' and switched back");
        } catch (Exception e) {
            LoggerUtil.error("Failed to perform action in frame: " + frameNameOrId);
            switchToDefaultContent(); // Ensure we switch back even on failure
            throw new RuntimeException(e);
        }
    }

    /**
     * Switch to frame by index and perform action, then switch back
     */
    public static void performActionInFrame(int frameIndex, Runnable action) {
        try {
            switchToFrameByIndex(frameIndex);
            action.run();
            switchToDefaultContent();
            LoggerUtil.info("Performed action in frame index " + frameIndex + " and switched back");
        } catch (Exception e) {
            LoggerUtil.error("Failed to perform action in frame index: " + frameIndex);
            switchToDefaultContent(); // Ensure we switch back even on failure
            throw new RuntimeException(e);
        }
    }


    /**
     * Check if currently inside a frame
     */
    public static boolean isInsideFrame() {
        try {
            DriverFactory.getDriver().switchTo().parentFrame();
            // If we successfully switched to parent, we were inside a frame
            LoggerUtil.info("Currently inside a frame");
            return true;
        } catch (NoSuchFrameException e) {
            // If exception thrown, we're at the top level
            LoggerUtil.info("Not inside any frame (at default content)");
            return false;
        }
    }


}