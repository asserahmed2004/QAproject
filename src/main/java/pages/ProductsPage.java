package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public class ProductsPage extends BasePage {

    @FindBy(css = ".features_items .product-image-wrapper")
    private List<WebElement> products;

    @FindBy(id = "search_product")
    private WebElement searchBox;

    @FindBy(id = "submit_search")
    private WebElement searchButton;

    @FindBy(css = ".single-products .productinfo p")
    private List<WebElement> productNames;

    // For hovering and adding to cart (using product index, 0-based)
    private By getAddToCartButtonByIndex(int index) {
        return By.cssSelector(".features_items .product-image-wrapper:nth-child(" + (index+1) + ") .productinfo .btn");
    }

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public int getProductCount() {
        waitForVisibility(products.get(0));
        return products.size();
    }

    public void searchProduct(String productName) {
        waitForVisibility(searchBox).sendKeys(productName);
        jsClick(searchButton);
    }

    public boolean isProductVisible(String productName) {
        return productNames.stream().anyMatch(p -> p.getText().equalsIgnoreCase(productName));
    }

    // Hover over a product (by index) and click "Add to cart"
    public void addProductToCart(int productIndex) {
        WebElement product = products.get(productIndex);
        Actions actions = new Actions(driver);
        actions.moveToElement(product).perform();
        WebElement addBtn = driver.findElement(getAddToCartButtonByIndex(productIndex));
        wait.until(ExpectedConditions.elementToBeClickable(addBtn));
        jsClick(addBtn);
    }

    // Get product name by index
    public String getProductName(int productIndex) {
        return productNames.get(productIndex).getText();
    }

    // Get product price by index (selects the price element inside the same product)
    public String getProductPrice(int productIndex) {
        By priceLocator = By.cssSelector(".features_items .product-image-wrapper:nth-child(" + (productIndex+1) + ") .productinfo h2");
        WebElement priceElement = driver.findElement(priceLocator);
        return priceElement.getText();  // e.g. "Rs. 500"
    }
}