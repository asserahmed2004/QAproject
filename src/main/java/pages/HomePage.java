package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(css = "a[href='/login']")
    private WebElement signupLoginLink;

    @FindBy(css = "a[href='/logout']")
    private WebElement logoutLink;

    @FindBy(css = "a[href='/products']")
    private WebElement productsLink;

    @FindBy(css = "a[href='/view_cart']")
    private WebElement cartLink;

    @FindBy(css = "a[href='/contact_us']")
    private WebElement contactUsLink;

    @FindBy(id = "susbscribe_email")
    private WebElement subscribeEmailField;

    @FindBy(id = "subscribe")
    private WebElement subscribeButton;

    @FindBy(css = ".alert-success")
    private WebElement subscribeSuccessMessage;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void goToHomePage() {
        driver.get("https://automationexercise.com/");
    }

    public void clickSignupLogin() {
        signupLoginLink.click();
    }

    public void clickLogout() {
        logoutLink.click();
    }

    public void clickProducts() {
        productsLink.click();
    }

    public void clickCart() {
        // Use JS click to avoid ad interception
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cartLink);
    }

    public void clickContactUs() {
        contactUsLink.click();
    }

    public void enterSubscribeEmail(String email) {
        subscribeEmailField.sendKeys(email);
    }

    public void clickSubscribe() {
        subscribeButton.click();
    }

    public String getSubscribeSuccessMessage() {
        waitForVisibility(subscribeSuccessMessage);
        return subscribeSuccessMessage.getText();
    }

    public boolean isLoggedIn() {
        try {
            return logoutLink.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public WebElement getLogoutLink() {
        return logoutLink;
    }
}