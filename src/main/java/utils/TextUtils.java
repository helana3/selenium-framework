package utils;

import base.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class TextUtils {

    private static final int DEFAULT_TIMEOUT = 10;


    public static void sendKeys(By locator, String text) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            element.sendKeys(text);
            LoggerUtil.info("Sent keys: " + text);
        } catch (Exception e) {
            LoggerUtil.error("Failed to send keys: " + text);
            throw new RuntimeException(e);
        }
    }

    /**
     * Get text from element
     */
    public static String getText(By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            String text = element.getText();
            LoggerUtil.info("Got text from element: " + text);
            return text;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get text from element: " + locator);
            throw new RuntimeException(e);
        }
    }



    /**
     * Get trimmed text from element
     */
    public static String getTrimmedText(By locator) {
        String text = getText(locator);
        return text.trim();
    }

    /**
     * Get attribute value from element
     */
    public static String getAttribute(By locator, String attributeName) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            String value = element.getAttribute(attributeName);
            LoggerUtil.info("Got attribute '" + attributeName + "': " + value);
            return value;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get attribute '" + attributeName + "' from element: " + locator);
            throw new RuntimeException(e);
        }
    }



    /**
     * Get text from multiple elements
     */
    public static List<String> getTextFromElements(By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
            List<WebElement> elements = DriverFactory.getDriver().findElements(locator);
            List<String> textList = elements.stream()
                    .map(WebElement::getText)
                    .collect(Collectors.toList());
            LoggerUtil.info("Got text from " + textList.size() + " elements");
            return textList;
        } catch (Exception e) {
            LoggerUtil.error("Failed to get text from multiple elements: " + locator);
            throw new RuntimeException(e);
        }
    }

    /**
     * Get length of text
     */
    public static int getTextLength(By locator) {
        String text = getText(locator);
        int length = text.length();
        LoggerUtil.info("Text length: " + length);
        return length;
    }



    /**
     * Clear text field and type new text
     */
    public static void clearAndType(By locator, String text) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.clear();
            element.sendKeys(text);
            LoggerUtil.info("Cleared and typed text: " + text);
        } catch (Exception e) {
            LoggerUtil.error("Failed to clear and type text");
            throw new RuntimeException(e);
        }
    }

    /**
     * Type text slowly (character by character)
     */
    public static void typeSlowly(By locator, String text, int delayInMillis) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.clear();

            for (char c : text.toCharArray()) {
                element.sendKeys(String.valueOf(c));
                Thread.sleep(delayInMillis);
            }
            LoggerUtil.info("Typed text slowly: " + text);
        } catch (Exception e) {
            LoggerUtil.error("Failed to type text slowly");
            throw new RuntimeException(e);
        }
    }


    /**
     * Get placeholder text
     */
    public static String getPlaceholder(By locator) {
        return getAttribute(locator, "placeholder");
    }

    /**
     * Check if text is displayed
     */
    public static boolean isTextDisplayed(By locator) {
        try {
            WebElement element = DriverFactory.getDriver().findElement(locator);
            boolean isDisplayed = element.isDisplayed() && !element.getText().isEmpty();
            LoggerUtil.info("Text displayed: " + isDisplayed);
            return isDisplayed;
        } catch (Exception e) {
            LoggerUtil.warn("Text not displayed");
            return false;
        }
    }

    /**
     * Extract numbers from text
     */
    public static String extractNumbers(By locator) {
        String text = getText(locator);
        String numbers = text.replaceAll("[^0-9]", "");
        LoggerUtil.info("Extracted numbers: " + numbers);
        return numbers;
    }

    /**
     * Extract letters from text
     */
    public static String extractLetters(By locator) {
        String text = getText(locator);
        String letters = text.replaceAll("[^a-zA-Z]", "");
        LoggerUtil.info("Extracted letters: " + letters);
        return letters;
    }
}