package tests;

import pages.HomePage;
import pages.ProductsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

public class ProductsTest extends BaseTest {

    @Test
    public void testProductListVisible() {
        HomePage home = new HomePage(driver);
        home.clickProducts();

        // Wait for products to load
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".features_items .product-image-wrapper")));
        List<WebElement> products = driver.findElements(By.cssSelector(".features_items .product-image-wrapper"));
        Assert.assertTrue(products.size() > 0, "Product list should contain items");
    }

    @Test
    public void testSearchProduct() {
        HomePage home = new HomePage(driver);
        home.clickProducts();

        // Search for "tshirt" (lowercase, common term)
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
        searchBox.sendKeys("tshirt");
        WebElement searchBtn = driver.findElement(By.id("submit_search"));
        searchBtn.click();

        // Wait for search results heading
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h2.title.text-center")));

        // Get all product names in search results
        List<WebElement> productNames = driver.findElements(By.cssSelector(".features_items .productinfo p"));
        boolean found = false;
        for (WebElement nameElem : productNames) {
            if (nameElem.getText().toLowerCase().contains("tshirt")) {
                found = true;
                break;
            }
        }
        Assert.assertTrue(found, "Search results should contain at least one product with 'tshirt'");
    }

}