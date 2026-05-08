package tests;

import pages.HomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class CartTest extends BaseTest {

    @Test
    public void testAddToCartAndVerify() {
        HomePage home = new HomePage(driver);
        home.clickProducts();

        // Wait for products to load and click the first "Add to cart" button
        List<WebElement> addButtons = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
            By.cssSelector(".productinfo .btn.add-to-cart")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addButtons.get(0));

        // Wait for the modal and click "View Cart"
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal-content")));
        WebElement viewCartBtn = modal.findElement(By.cssSelector("a[href='/view_cart']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", viewCartBtn);

        // Wait for cart page to load
        wait.until(ExpectedConditions.urlContains("/view_cart"));
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");

        // .cart_description h4 a is the actual product name element on this site
        WebElement productNameElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector(".cart_description h4 a")
        ));

        Assert.assertFalse(productNameElement.getText().isEmpty(), "Cart should contain at least one product");
    }

    // Test Case 12: Add two products to cart and verify details
    @Test
    public void testAddTwoProductsToCart() {
        HomePage home = new HomePage(driver);
        home.clickProducts();

        // Wait for all "Add to cart" buttons to load
        List<WebElement> addButtons = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
            By.cssSelector(".productinfo .btn.add-to-cart")
        ));

        // Read first product details before clicking
        List<WebElement> productNames = driver.findElements(By.cssSelector(".productinfo p"));
        List<WebElement> productPrices = driver.findElements(By.cssSelector(".productinfo h2"));
        String firstProductName = productNames.get(0).getText();
        String firstProductPrice = productPrices.get(0).getText();

        // ----- Add first product -----
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addButtons.get(0));

        // Wait for modal and click "Continue Shopping"
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal-content")));
        WebElement continueBtn = modal.findElement(By.cssSelector(".modal-footer .btn"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", continueBtn);

        // Wait for the modal to fully disappear
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".modal-content")));

        // Read second product details
        String secondProductName = productNames.get(1).getText();
        String secondProductPrice = productPrices.get(1).getText();

        // ----- Add second product -----
        WebElement secondAddBtn = addButtons.get(1);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", secondAddBtn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", secondAddBtn);

        // Wait for modal again and click "View Cart"
        modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal-content")));
        WebElement viewCartBtn = modal.findElement(By.cssSelector("a[href='/view_cart']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", viewCartBtn);

        // Wait for cart page
        wait.until(ExpectedConditions.urlContains("/view_cart"));
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");

        // Wait for cart items to load
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cart_description h4 a")));

        // Get cart items using actual selectors from the site
        var cartProductNames = driver.findElements(By.cssSelector(".cart_description h4 a"));
        var cartProductPrices = driver.findElements(By.cssSelector(".cart_price p"));
        var cartProductTotals = driver.findElements(By.cssSelector(".cart_total p"));

        Assert.assertEquals(cartProductNames.size(), 2, "Cart should contain exactly 2 items");

        // Verify names and prices (quantity=1 so price should equal total)
        Assert.assertEquals(cartProductNames.get(0).getText(), firstProductName);
        Assert.assertEquals(cartProductPrices.get(0).getText(), firstProductPrice);
        Assert.assertEquals(cartProductTotals.get(0).getText(), firstProductPrice);

        Assert.assertEquals(cartProductNames.get(1).getText(), secondProductName);
        Assert.assertEquals(cartProductPrices.get(1).getText(), secondProductPrice);
        Assert.assertEquals(cartProductTotals.get(1).getText(), secondProductPrice);
    }
}
