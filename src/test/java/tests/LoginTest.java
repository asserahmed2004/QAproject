package tests;

import pages.HomePage;
import pages.LoginPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() {
        // Replace with your valid credentials from SignupTest
        String email = "asserahmed2004@gmail.com";  // Update after signup
        String password = "13112004";                // Update after signup

        HomePage home = new HomePage(driver);
        home.clickSignupLogin();

        LoginPage login = new LoginPage(driver);
        login.login(email, password);

        wait.until(ExpectedConditions.visibilityOf(home.getLogoutLink()));
        Assert.assertTrue(home.isLoggedIn(), "User should be logged in");
    }
}