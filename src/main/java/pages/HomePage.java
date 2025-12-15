//package pages;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//
//public class HomePage extends MethodHandles {
//    public HomePage(WebDriver driver) {
//        super(driver);
//    }
//
//     //Locators
//      private static final By InHomePage=By.xpath("//*[text()=\"نحو منظومة توريد أكثر كفاءة، شفافية، واستدامة\"]");
//      private static final By registerButton= By.xpath("/html/body/div[2]/header/div/div/div/div[2]/a[1]/button");
//
//
//    //Method
//
//    public static String InHomePage(){
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(InHomePage));
//        return getText(InHomePage);
//    }
//
//
//    public static RegisterPage registerButton(){
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(registerButton));
//        click(registerButton);
//        return new RegisterPage(driver);
//
//    }
//}
