//package pages;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//
//public class RegisterPage extends MethodHandles {
//
//    public RegisterPage(WebDriver driver) {
//        super(driver);
//    }
//
//    //Locators
//    private static final By InRegisterPage = By.xpath("//*[text()=\"أختر نوع حسابك\"]");
//    private static final By supplierCard=By.xpath("//*[@aria-label=\"مورّد مواد خام\"]");
//    private static final By registerButton=By.xpath("//*[text()=\"تسجيل\"]");
//    private static final By nationalIDField=By.id("nationalId");
//    private static final By nameField=By.id("name");
//    private static final By phoneField=By.id("phone");
//    private static final By emailField=By.id("email");
//    private static final By passwordField=By.id("password");
//    private static final By confirmPasswordField=By.id("confirmPassword");
//    private static final By registerButtonInRegistrationForm=By.xpath("//*[@aria-label=\"تسجيل\"]");
//    private static final By verifyButton = By.xpath("//*[@aria-label=\"تحقق\"]");
//
//
//
//
//
//    //Methods
//    public static String InRegisterPage(){
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(InRegisterPage));
//        return getText(InRegisterPage);
//    }
//
//
//    public static void supplierCard(){
//       click(supplierCard);
//    }
//
//
//    public static void registerButton(){
//        click(registerButton);
//    }
//
//    public static void nationalIDField(String nationalID){
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(nationalIDField));
//        sendKeys(nationalIDField, nationalID);
//    }
//
//    public static void nameField(String name){
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField));
//        sendKeys(nameField, name);
//    }
//
//    public static void phoneField(String phone){
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(phoneField));
//        sendKeys(phoneField, phone);
//    }
//    public static void emailField(String email){
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
//        sendKeys(emailField, email);
//    }
//    public static void passwordField(String password){
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
//        sendKeys(passwordField, password);
//    }
//    public static void confirmPasswordField(String confirmPassword){
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordField));
//        sendKeys(confirmPasswordField, confirmPassword);
//    }
//
//    public static void registerButtonInRegistrationForm(){
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(registerButtonInRegistrationForm));
//        click(registerButtonInRegistrationForm);
//    }
//
//
//
//    public static void enterOtp() {
//        String otp = "000000";
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//        for (int i = 0; i < otp.length(); i++) {
//            WebElement field = wait.until(
//                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@data-index='" + i + "']"))
//            );
//            field.sendKeys(String.valueOf(otp.charAt(i)));
//        }
//    }
//
//    public static OrganizationDataPage verifyButton() {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(verifyButton));
//        click(verifyButton);
//        return new OrganizationDataPage(driver);
//
//
//    }
//
//
//}
