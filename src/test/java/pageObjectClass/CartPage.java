package pageObjectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class CartPage {

    private WebDriver driver;

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // WebElements
    private By cartTitle = By.className("title");
    private By continueShopping = By.id("continue-shopping");
    private By checkout = By.id("checkout");
    private By cartItemName = By.className("inventory_item_name");
    private By cartItemPrice = By.className("inventory_item_price");
    private By cartItemQty = By.className("cart_quantity");
    private By removeButton = By.xpath("//button[contains(text(),'Remove')]");
    private By checkoutButton = By.id("checkout");


    // Actions

    public String getCartTitle() {
        return driver.findElement(cartTitle).getText();
    }

    public String getProductName() {
        return driver.findElement(cartItemName).getText();
    }

    public String getProductPrice() {
        return driver.findElement(cartItemPrice).getText().replace("$", "");
    }

    public String getProductQty() {
        return driver.findElement(cartItemQty).getText();
    }

    public void clickContinueShopping() {
        driver.findElement(continueShopping).click();
    }

    public void clickCheckout() {
        driver.findElement(checkout).click();
    }

    public void clickRemove() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", driver.findElement(removeButton));
    }

    public void clickCheckoutButton() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", driver.findElement(checkoutButton));
    }
}
