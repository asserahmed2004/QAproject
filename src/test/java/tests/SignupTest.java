package tests;

import pages.HomePage;
import pages.SignupPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SignupTest extends BaseTest {

    @Test
    public void testNewUserSignup() {
        String uniqueEmail = "user" + System.currentTimeMillis() + "@test.com";
        HomePage home = new HomePage(driver);
        home.clickSignupLogin();

        SignupPage signup = new SignupPage(driver);
        signup.enterSignupName("Test User");
        signup.enterSignupEmail(uniqueEmail);
        signup.clickSignup();

        signup.fillAccountInformation("12345", "15", "5", "1990");
        signup.fillAddressInfo("Test", "User", "123 Main St", "India", "MH", "Mumbai", "400001", "9876543210");
        signup.clickCreateAccount();

        // Wait for account creation success message (optional)
        // Then click continue
        signup.clickContinue();

        // Wait for home page to reload and logout link to appear
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(home.getLogoutLink()));

        Assert.assertTrue(home.isLoggedIn(), "Signup should log user in");
    }
}