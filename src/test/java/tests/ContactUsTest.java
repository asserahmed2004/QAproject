package tests;

import pages.HomePage;
import pages.ContactUsPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.File;

public class ContactUsTest extends BaseTest {

    @Test
    public void testContactUsWithFileUpload() {
        HomePage home = new HomePage(driver);
        home.clickContactUs();

        ContactUsPage contact = new ContactUsPage(driver);
        contact.enterName("John Doe");
        contact.enterEmail("john@example.com");
        contact.enterSubject("Inquiry");
        contact.enterMessage("This is a test message.");

        // Create dummy file
        String filePath = System.getProperty("user.dir") + File.separator + "testfile.txt";
        File file = new File(filePath);
        if (!file.exists()) {
            try { file.createNewFile(); } catch (Exception e) {}
        }
        contact.uploadFile(filePath);
        contact.clickSubmit();

        Assert.assertTrue(contact.getSuccessMessage().contains("Success"), "Contact form should submit successfully");
    }
}
