package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public class CartPage extends BasePage {

    @FindBy(css = ".cart_description .product-name")
    private List<WebElement> productNames;

    @FindBy(css = ".cart_price p")
    private List<WebElement> productPrices;

    @FindBy(css = ".cart_quantity button")
    private List<WebElement> productQuantities;

    @FindBy(css = ".cart_total p")
    private List<WebElement> productTotals;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public int getCartItemCount() {
        wait.until(ExpectedConditions.visibilityOfAllElements(productNames));
        return productNames.size();
    }

    public String getProductName(int index) {
        return productNames.get(index).getText();
    }

    public String getProductPrice(int index) {
        return productPrices.get(index).getText();  // e.g. "Rs. 500"
    }

    public String getProductQuantity(int index) {
        return productQuantities.get(index).getText();
    }

    public String getProductTotal(int index) {
        return productTotals.get(index).getText();  // e.g. "Rs. 500"
    }

    public boolean verifyProductDetails(int index, String expectedName, String expectedPrice, String expectedQuantity, String expectedTotal) {
        return getProductName(index).equals(expectedName) &&
               getProductPrice(index).equals(expectedPrice) &&
               getProductQuantity(index).equals(expectedQuantity) &&
               getProductTotal(index).equals(expectedTotal);
    }
}