package utils;

import base.DriverFactory;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class WindowUtils {

    /**
     * Get current window handle
     */
    public static String getCurrentWindowHandle() {
        try {
            String handle = DriverFactory.getDriver().getWindowHandle();
            LoggerUtil.info("Current window handle: " + handle);
            return handle;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get current window handle");
            throw new RuntimeException(e);
        }
    }

    /**
     * Get all window handles (IDs)
     */
    public static Set<String> getAllWindowHandles() {
        try {
            Set<String> handles = DriverFactory.getDriver().getWindowHandles();
            LoggerUtil.info("Total windows: " + handles.size());
            return handles;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get all window handles");
            throw new RuntimeException(e);
        }
    }

    /**
     * Get number of open windows
     */
    public static int getWindowCount() {
        int count = getAllWindowHandles().size();
        LoggerUtil.info("Window count: " + count);
        return count;
    }

    /**
     * Switch to window by index (0-based)
     */
    public static void switchToWindowByIndex(int index) {
        try {
            List<String> handles = new ArrayList<>(getAllWindowHandles());
            DriverFactory.getDriver().switchTo().window(handles.get(index));
            LoggerUtil.info("Switched to window index: " + index);
        } catch (Exception e) {
            LoggerUtil.error("Failed to switch to window index: " + index);
            throw new RuntimeException(e);
        }
    }

    /**
     * Switch to window by handle
     */
    public static void switchToWindowByID(String windowID) {
        try {
            DriverFactory.getDriver().switchTo().window(windowID);
            LoggerUtil.info("Switched to window: " + windowID);
        } catch (Exception e) {
            LoggerUtil.error("Failed to switch to window: " + windowID);
            throw new RuntimeException(e);
        }
    }

    /**
     * Switch to new window (latest opened)
     */
    public static void switchToLatestWindow() {
        try {
            List<String> handles = new ArrayList<>(getAllWindowHandles());
            DriverFactory.getDriver().switchTo().window(handles.get(handles.size() - 1));
            LoggerUtil.info("Switched to new window");
        } catch (Exception e) {
            LoggerUtil.error("Failed to switch to new window");
            throw new RuntimeException(e);
        }
    }

    /**
     * Switch to parent window (first window)
     */
    public static void switchToParentWindow() {
        switchToWindowByIndex(0);
        LoggerUtil.info("Switched to parent window");
    }

    /**
     * Close current window
     */
    public static void closeCurrentWindow() {
        try {
            DriverFactory.getDriver().close();
            LoggerUtil.info("Closed current window");
        } catch (Exception e) {
            LoggerUtil.error("Failed to close current window");
            throw new RuntimeException(e);
        }
    }

    /**
     * Close window by index
     */
    public static void closeWindowByIndex(int index) {
        try {
            String currentHandle = getCurrentWindowHandle();
            switchToWindowByIndex(index);
            DriverFactory.getDriver().close();
            DriverFactory.getDriver().switchTo().window(currentHandle);
            LoggerUtil.info("Closed window at index: " + index);
        } catch (Exception e) {
            LoggerUtil.error("Failed to close window at index: " + index);
            throw new RuntimeException(e);
        }
    }

    /**
     * Get current window title
     */
    public static String getWindowTitle() {
        try {
            String title = DriverFactory.getDriver().getTitle();
            LoggerUtil.info("Window title: " + title);
            return title;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get window title");
            throw new RuntimeException(e);
        }
    }

    /**
     * Get current window URL
     */
    public static String getWindowUrl() {
        try {
            String url = DriverFactory.getDriver().getCurrentUrl();
            LoggerUtil.info("Window URL: " + url);
            return url;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get window URL");
            throw new RuntimeException(e);
        }
    }

    /**
     * Maximize window
     */
    public static void maximizeWindow() {
        try {
            DriverFactory.getDriver().manage().window().maximize();
            LoggerUtil.info("Window maximized");
        } catch (Exception e) {
            LoggerUtil.error("Failed to maximize window");
            throw new RuntimeException(e);
        }
    }

    /**
     * Minimize window
     */
    public static void minimizeWindow() {
        try {
            DriverFactory.getDriver().manage().window().minimize();
            LoggerUtil.info("Window minimized");
        } catch (Exception e) {
            LoggerUtil.error("Failed to minimize window");
            throw new RuntimeException(e);
        }
    }

    /**
     * Enter fullscreen mode
     */
    public static void fullscreenWindow() {
        try {
            DriverFactory.getDriver().manage().window().fullscreen();
            LoggerUtil.info("Window in fullscreen mode");
        } catch (Exception e) {
            LoggerUtil.error("Failed to enter fullscreen mode");
            throw new RuntimeException(e);
        }
    }

    /**
     * Set window size
     */
    public static void setWindowSize(int width, int height) {
        try {
            DriverFactory.getDriver().manage().window().setSize(new Dimension(width, height));
            LoggerUtil.info("Window size set to: " + width + "x" + height);
        } catch (Exception e) {
            LoggerUtil.error("Failed to set window size");
            throw new RuntimeException(e);
        }
    }

    /**
     * Set window position
     */
    public static void setWindowPosition(int x, int y) {
        try {
            DriverFactory.getDriver().manage().window().setPosition(new Point(x, y));
            LoggerUtil.info("Window position set to: x=" + x + ", y=" + y);
        } catch (Exception e) {
            LoggerUtil.error("Failed to set window position");
            throw new RuntimeException(e);
        }
    }

    /**
     * Get window size
     */
    public static Dimension getWindowSize() {
        try {
            Dimension size = DriverFactory.getDriver().manage().window().getSize();
            LoggerUtil.info("Window size: " + size.getWidth() + "x" + size.getHeight());
            return size;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get window size");
            throw new RuntimeException(e);
        }
    }

    /**
     * Get window position
     */
    public static Point getWindowPosition() {
        try {
            Point position = DriverFactory.getDriver().manage().window().getPosition();
            LoggerUtil.info("Window position: x=" + position.getX() + ", y=" + position.getY());
            return position;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get window position");
            throw new RuntimeException(e);
        }
    }

    /**
     * Open new tab
     */
    public static void openNewTab() {
        try {
            DriverFactory.getDriver().switchTo().newWindow(org.openqa.selenium.WindowType.TAB);
            LoggerUtil.info("Opened new tab");
        } catch (Exception e) {
            LoggerUtil.error("Failed to open new tab");
            throw new RuntimeException(e);
        }
    }

    /**
     * Open new window
     */
    public static void openNewWindow() {
        try {
            DriverFactory.getDriver().switchTo().newWindow(org.openqa.selenium.WindowType.WINDOW);
            LoggerUtil.info("Opened new window");
        } catch (Exception e) {
            LoggerUtil.error("Failed to open new window");
            throw new RuntimeException(e);
        }
    }

    /**
     * Refresh current window
     */
    public static void refreshWindow() {
        try {
            DriverFactory.getDriver().navigate().refresh();
            LoggerUtil.info("Window refreshed");
        } catch (Exception e) {
            LoggerUtil.error("Failed to refresh window");
            throw new RuntimeException(e);
        }
    }
}