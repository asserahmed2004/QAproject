package tests;

import pages.HomePage;
import pages.CartPage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    // Original test – uses direct JS click and "View Cart" from modal
    @Test
    public void testAddToCartAndVerify() {
        HomePage home = new HomePage(driver);
        home.clickProducts();

        // Wait for the first "Add to cart" button and click it using JS
        WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector(".productinfo .btn")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addToCartBtn);

        // Wait for the modal to appear (the modal contains both buttons)
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal-content")));

        // Click "View Cart" button inside the modal
        WebElement viewCartBtn = modal.findElement(By.cssSelector("a[href='/view_cart']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", viewCartBtn);

        // Wait for cart page to load
        wait.until(ExpectedConditions.urlContains("/view_cart"));

        // Wait for product name element to be present in the cart
        WebElement productNameElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector(".cart_description .product-name")
        ));

        Assert.assertFalse(productNameElement.getText().isEmpty(), "Cart should contain at least one product");
    }

    // Test Case 12: Add two products to cart and verify details
    @Test
    public void testAddTwoProductsToCart() {
        HomePage home = new HomePage(driver);
        home.clickProducts();

        // ----- Add first product -----
        WebElement firstAddBtn = wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector(".productinfo .btn")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstAddBtn);

        // Wait for modal and store product details from modal? Actually we need product name/price from product page.
        // We'll get them before clicking add (already done before modal appears)
        String firstProductName = driver.findElement(By.cssSelector(".productinfo p")).getText();
        String firstProductPrice = driver.findElement(By.cssSelector(".productinfo h2")).getText();

        // Wait for modal visibility
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal-content")));

        // Click "Continue Shopping" for first product (we want to add second)
        WebElement continueBtn = modal.findElement(By.cssSelector(".modal-footer .btn"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", continueBtn);

        // ----- Add second product (index 1) -----
        WebElement secondAddBtn = wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector(".features_items .product-image-wrapper:nth-child(2) .productinfo .btn")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", secondAddBtn);

        String secondProductName = driver.findElement(By.cssSelector(".features_items .product-image-wrapper:nth-child(2) .productinfo p")).getText();
        String secondProductPrice = driver.findElement(By.cssSelector(".features_items .product-image-wrapper:nth-child(2) .productinfo h2")).getText();

        // Wait for modal again and click "View Cart"
        modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal-content")));
        WebElement viewCartBtn = modal.findElement(By.cssSelector("a[href='/view_cart']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", viewCartBtn);

        // Wait for cart page
        wait.until(ExpectedConditions.urlContains("/view_cart"));

        // Wait for cart items to load
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cart_description .product-name")));

        // Get cart items
        var productNames = driver.findElements(By.cssSelector(".cart_description .product-name"));
        var productPrices = driver.findElements(By.cssSelector(".cart_price p"));
        var productQuantities = driver.findElements(By.cssSelector(".cart_quantity button"));
        var productTotals = driver.findElements(By.cssSelector(".cart_total p"));

        Assert.assertEquals(productNames.size(), 2, "Cart should contain exactly 2 items");

        // Verify first product
        Assert.assertEquals(productNames.get(0).getText(), firstProductName);
        Assert.assertEquals(productPrices.get(0).getText(), firstProductPrice);
        Assert.assertEquals(productQuantities.get(0).getText(), "1");
        Assert.assertEquals(productTotals.get(0).getText(), firstProductPrice);

        // Verify second product
        Assert.assertEquals(productNames.get(1).getText(), secondProductName);
        Assert.assertEquals(productPrices.get(1).getText(), secondProductPrice);
        Assert.assertEquals(productQuantities.get(1).getText(), "1");
        Assert.assertEquals(productTotals.get(1).getText(), secondProductPrice);
    }
}