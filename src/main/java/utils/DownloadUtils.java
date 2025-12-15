package utils;

import base.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import java.time.Duration;

public class DownloadUtils {

    private static final int DEFAULT_TIMEOUT = 10;
    private static final String DEFAULT_DOWNLOAD_PATH = System.getProperty("user.dir") + "/downloads";
    private static WebDriverWait wait;

    /**
     * Get the default download directory path
     */
    public static String getDownloadPath() {
        return DEFAULT_DOWNLOAD_PATH;
    }

    /**
     * Create download directory if it doesn't exist
     */
    public static void createDownloadDirectory() {
        try {
            File downloadDir = new File(DEFAULT_DOWNLOAD_PATH);
            downloadDir.mkdirs();
            LoggerUtil.info("Download directory ready: " + DEFAULT_DOWNLOAD_PATH);
        } catch (Exception e) {
            LoggerUtil.error("Failed to create download directory: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    /**
     * Click download button
     */
    public static void clickDownloadButton(By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.click();
            LoggerUtil.info("Clicked download button");
        } catch (Exception e) {
            LoggerUtil.error("Failed to click download button");
            throw new RuntimeException(e);
        }
    }

    /**
     * Get downloaded file by name
     */
    public static File getDownloadedFileByName(String fileName) {
        try {
            File file = new File(DEFAULT_DOWNLOAD_PATH + "/" + fileName);
            LoggerUtil.info("Retrieved file: " + fileName);
            return file;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get file: " + fileName);
            throw new RuntimeException(e);
        }
    }

    /**
     * Check if file exists
     */
    public static boolean isFileDownloaded(String fileName) {
        try {
            File file = new File(DEFAULT_DOWNLOAD_PATH + "/" + fileName);
            boolean exists = file.exists();
            LoggerUtil.info("File exists: " + exists);
            return exists;
        } catch (Exception e) {
            LoggerUtil.error("Failed to check file: " + fileName);
            throw new RuntimeException(e);
        }
    }

    /**
     * Get file size in bytes
     */
    public static long getFileSize(String fileName) {
        try {
            File file = new File(DEFAULT_DOWNLOAD_PATH + "/" + fileName);
            long size = file.length();
            LoggerUtil.info("File size: " + size + " bytes");
            return size;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get file size: " + fileName);
            throw new RuntimeException(e);
        }
    }

    /**
     * Delete specific file
     */
    public static void deleteFile(String fileName) {
        try {
            File file = new File(DEFAULT_DOWNLOAD_PATH + "/" + fileName);
            file.delete();
            LoggerUtil.info("Deleted file: " + fileName);
        } catch (Exception e) {
            LoggerUtil.error("Failed to delete file: " + fileName);
            throw new RuntimeException(e);
        }
    }


    /**
     * Simple hard wait for download (in seconds)
     */
    public static void waitForDownload(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
            LoggerUtil.info("Waited for download: " + seconds + " seconds");
        } catch (Exception e) {
            LoggerUtil.error("Failed to wait for download");
            throw new RuntimeException(e);
        }
    }
}