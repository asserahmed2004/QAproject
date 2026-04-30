package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SignupPage extends BasePage {

    @FindBy(css = "input[data-qa='signup-name']")
    private WebElement signupNameField;

    @FindBy(css = "input[data-qa='signup-email']")
    private WebElement signupEmailField;

    @FindBy(css = "button[data-qa='signup-button']")
    private WebElement signupButton;

    @FindBy(id = "id_gender1")
    private WebElement genderMr;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "days")
    private WebElement daysDropdown;

    @FindBy(id = "months")
    private WebElement monthsDropdown;

    @FindBy(id = "years")
    private WebElement yearsDropdown;

    @FindBy(id = "first_name")
    private WebElement firstNameField;

    @FindBy(id = "last_name")
    private WebElement lastNameField;

    @FindBy(id = "address1")
    private WebElement addressField;

    @FindBy(id = "country")
    private WebElement countryDropdown;

    @FindBy(id = "state")
    private WebElement stateField;

    @FindBy(id = "city")
    private WebElement cityField;

    @FindBy(id = "zipcode")
    private WebElement zipcodeField;

    @FindBy(id = "mobile_number")
    private WebElement mobileNumberField;

    @FindBy(css = "button[data-qa='create-account']")
    private WebElement createAccountButton;

    @FindBy(css = "a[data-qa='continue-button']")
    private WebElement continueButton;

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    public void enterSignupName(String name) {
        signupNameField.sendKeys(name);
    }

    public void enterSignupEmail(String email) {
        signupEmailField.sendKeys(email);
    }

    public void clickSignup() {
        jsClick(signupButton);
    }

    public void fillAccountInformation(String password, String day, String month, String year) {
        jsClick(genderMr);
        passwordField.sendKeys(password);
        new Select(daysDropdown).selectByValue(day);
        new Select(monthsDropdown).selectByValue(month);
        new Select(yearsDropdown).selectByValue(year);
    }

    public void fillAddressInfo(String firstName, String lastName, String address, 
                                String country, String state, String city, 
                                String zipcode, String mobile) {
        firstNameField.sendKeys(firstName);
        lastNameField.sendKeys(lastName);
        addressField.sendKeys(address);
        new Select(countryDropdown).selectByVisibleText(country);
        stateField.sendKeys(state);
        cityField.sendKeys(city);
        zipcodeField.sendKeys(zipcode);
        mobileNumberField.sendKeys(mobile);
    }

    public void clickCreateAccount() {
        jsClick(createAccountButton);
        wait.until(ExpectedConditions.visibilityOf(continueButton));
    }

    public void clickContinue() {
        jsClick(continueButton);
    }
}