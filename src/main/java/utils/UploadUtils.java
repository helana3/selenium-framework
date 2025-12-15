package utils;

import base.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import java.time.Duration;

public class UploadUtils {

    private static final int DEFAULT_TIMEOUT = 10;

    /**
     * Upload file by sending file path to input element
     */
    public static void uploadFile(By locator, String filePath) {
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                throw new RuntimeException("File not found: " + filePath);
            }
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            WebElement uploadElement = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            uploadElement.sendKeys(file.getAbsolutePath());
            LoggerUtil.info("File uploaded: " + file.getName());
        } catch (Exception e) {
            LoggerUtil.error("Failed to upload file: " + filePath);
            throw new RuntimeException(e);
        }
    }


    /**
     * Upload multiple files
     */
    public static void uploadMultipleFiles(By locator, String... filePaths) {
        try {
            StringBuilder allPaths = new StringBuilder();
            for (String filePath : filePaths) {
                File file = new File(filePath);
                if (!file.exists()) {
                    throw new RuntimeException("File not found: " + filePath);
                }
                if (allPaths.length() > 0) {
                    allPaths.append("\n");
                }
                allPaths.append(file.getAbsolutePath());
            }
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            WebElement uploadElement = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            uploadElement.sendKeys(allPaths.toString());
            LoggerUtil.info("Uploaded " + filePaths.length + " files");
        } catch (Exception e) {
            LoggerUtil.error("Failed to upload multiple files");
            throw new RuntimeException(e);
        }
    }



    /**
     * Get absolute file path
     */
    public static String getAbsolutePath(String filePath) {
        File file = new File(filePath);
        String absolutePath = file.getAbsolutePath();
        LoggerUtil.info("Absolute path: " + absolutePath);
        return absolutePath;
    }



    /**
     * Upload file from test data folder
     */
    public static void uploadFileFromTestData(By locator, String fileName) {
        try {
            String testDataPath = System.getProperty("user.dir") + "/testdata/" + fileName;
            uploadFile(locator, testDataPath);
        } catch (Exception e) {
            LoggerUtil.error("Failed to upload file from testdata: " + fileName);
            throw new RuntimeException(e);
        }
    }
}