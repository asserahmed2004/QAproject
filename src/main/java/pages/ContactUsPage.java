package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ContactUsPage extends BasePage {

    @FindBy(css = "input[data-qa='name']")
    private WebElement nameField;

    @FindBy(css = "input[data-qa='email']")
    private WebElement emailField;

    @FindBy(css = "input[data-qa='subject']")
    private WebElement subjectField;

    @FindBy(css = "textarea[data-qa='message']")
    private WebElement messageField;

    @FindBy(css = "input[name='upload_file']")
    private WebElement fileUploadInput;

    @FindBy(css = "input[data-qa='submit-button']")
    private WebElement submitButton;

    @FindBy(css = ".contact-form .alert-success")
    private WebElement successMessage;

    public ContactUsPage(WebDriver driver) {
        super(driver);
    }

    public void enterName(String name) {
        nameField.sendKeys(name);
    }

    public void enterEmail(String email) {
        emailField.sendKeys(email);
    }

    public void enterSubject(String subject) {
        subjectField.sendKeys(subject);
    }

    public void enterMessage(String message) {
        messageField.sendKeys(message);
    }

    public void uploadFile(String filePath) {
        fileUploadInput.sendKeys(filePath);
    }

    public void clickSubmit() {
        submitButton.click();
        driver.switchTo().alert().accept(); // acknowledges alert
    }

    public String getSuccessMessage() {
        return successMessage.getText();
    }
}
