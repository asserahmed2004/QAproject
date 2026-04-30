package tests;

import pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SubscriptionTest extends BaseTest {

    @Test
    public void testSubscribeInFooter() {
        HomePage home = new HomePage(driver);
        home.enterSubscribeEmail("test@example.com");
        home.clickSubscribe();

        String msg = home.getSubscribeSuccessMessage();
        Assert.assertTrue(msg.contains("You have been successfully subscribed"), "Subscription should succeed");
    }
}
