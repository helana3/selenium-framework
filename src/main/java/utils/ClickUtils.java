package utils;
import base.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.sql.DriverManager;
import java.time.Duration;

public class ClickUtils{
private static WebDriverWait wait;
private static final int DEFAULT_TIMEOUT = 10;


    public static void clickOnElement(By locator , String description ) {
        try {
            wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            wait.until(ExpectedConditions.elementToBeClickable(locator));
            DriverFactory.getDriver().findElement(locator).click();
            LoggerUtil.info("Clicked on: " + description);

        } catch (Exception e){
       LoggerUtil.error("Failed to click on element: " + description );
       throw e;
        }
    }



        /**
         * Click using JavaScript Executor (useful when standard click fails)
         */
        public static void clickUsingJS(By locator, String description) {
            try {
                wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
                WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
                JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getDriver();
                js.executeScript("arguments[0].click();", element);
                LoggerUtil.info("Clicked using JS on: " + description);
            } catch (Exception e) {
                LoggerUtil.error("Failed to click using JS on element: " + description);
                throw e;
            }
        }


        /**
         * Click using Actions class (useful for complex interactions)
         */
        public static void clickUsingActions(By locator, String description) {
            try {
                WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
                WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
                Actions actions = new Actions(DriverFactory.getDriver());
                actions.moveToElement(element).click().build().perform();
                LoggerUtil.info("Clicked using Actions on: " + description);
            } catch (Exception e) {
                LoggerUtil.error("Failed to click using Actions on element: " + description);
                throw e;
            }
        }


        /**
         * Double click on element
         */
        public static void doubleClick(By locator, String description)  {
            try {
                WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
                WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
                Actions actions = new Actions(DriverFactory.getDriver());
                actions.doubleClick(element).build().perform();
                LoggerUtil.info("Double clicked on: " + description);
            } catch (Exception e) {
                LoggerUtil.error("Failed to double click on element: " + description);
                throw e;
            }
        }

        /**
         * Right click (context click) on element
         */
        public static void rightClick(By locator, String description ) {
            try {
                WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
                WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
                Actions actions = new Actions(DriverFactory.getDriver());
                actions.contextClick(element).build().perform();
                LoggerUtil.info("Right clicked on: " + description);
            } catch (Exception e) {
                LoggerUtil.error("Failed to right click on element: " + description);
                throw e;
            }
        }

        /**
         * Click and hold on element
         */
        public static void clickAndHold(By locator, String description ) {
            try {
                WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
                WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
                Actions actions = new Actions(DriverFactory.getDriver());
                actions.clickAndHold(element).build().perform();
                LoggerUtil.info("Click and hold on: " + description);
            } catch (Exception e) {
                LoggerUtil.error("Failed to click and hold on element: " + description);
                throw e;
            }
        }



        /**
         * Click if element is present (doesn't throw exception if not found)
         */
        public static boolean clickIfPresent(By locator, String description) {
            try {
                WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
                WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
                element.click();
                LoggerUtil.info("Clicked on: " + description);
                return true;
            } catch (Exception e) {
                LoggerUtil.warn("Element not present to click: " + description);
                return false;
            }
        }



}


