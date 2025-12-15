package screen_test;

import base.Base;
import net.bytebuddy.asm.Advice;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegisterPage;

public class RegisterTest extends Base {

    @Test
    public void testRegister() {
        HomePage.registerButton();
        Assert.assertEquals(RegisterPage.InRegisterPage(),"أختر نوع حسابك");
        RegisterPage.supplierCard();
        RegisterPage.registerButton();
        RegisterPage.nationalIDField("1090497843");
        RegisterPage.nameField("John Doe");
        RegisterPage.phoneField("548041337");
        RegisterPage.emailField("john023@gmail.com");
        RegisterPage.passwordField("Test123!");
        RegisterPage.confirmPasswordField("Test123!");
        RegisterPage.registerButtonInRegistrationForm();
        RegisterPage.enterOtp();



        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        System.out.println(driver.getPageSource()); // 🔍 هنبحث جوّا ده عن "تحقق"

        RegisterPage.verifyButton();
    }
}
