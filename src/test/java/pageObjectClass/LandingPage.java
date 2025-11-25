package pageObjectClass;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LandingPage {

    private WebDriver driver;
    private WebDriverWait wait;
    // Constructor
    public LandingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By menuButton = By.id("react-burger-menu-btn");
    private By closeMenuButton = By.cssSelector(".bm-cross-button button");
    private By allItemsLink = By.id("inventory_sidebar_link");
    private By aboutLink = By.id("about_sidebar_link");
    private By resetAppLink = By.id("reset_sidebar_link");
    private By logoutLink = By.id("logout_sidebar_link");
    private By appLogo = By.className("app_logo");
    private By cartIcon = By.className("shopping_cart_link");
    private By cartBadge = By.className("shopping_cart_badge");
    private By pageTitle = By.cssSelector("span.title[data-test='title']");
    private By sortDropdown = By.className("product_sort_container");
    private By productList = By.className("inventory_item");
    private By productName = By.className("inventory_item_name");
    private By productPrice = By.className("inventory_item_price");

    // Menu Actions
    public void clickMenu() {
        driver.findElement(menuButton).click();
    }

    public void closeMenu() {
        driver.findElement(closeMenuButton).click();
    }

    public void clickAllItems() {
        driver.findElement(allItemsLink).click();
    }

    public void clickAbout() {
        driver.findElement(aboutLink).click();
    }

    public void clickResetApp() {
        driver.findElement(resetAppLink).click();
    }

    public void clickLogout() {
        driver.findElement(logoutLink).click();
    }

    // Cart Actions
    public boolean isCartIconVisible() {
        return driver.findElement(cartIcon).isDisplayed();
    }

    public boolean isCartBadgeVisible() {
        return driver.findElement(cartBadge).isDisplayed();
    }

    public void clickCartIcon() {
        driver.findElement(cartIcon).click();
    }

    // Page Info
    public String getAppLogoText() {
        return driver.findElement(appLogo).getText();
    }

    public boolean isPageTitleVisible() {
        return driver.findElement(pageTitle).isDisplayed();
    }

    public String getPageTitleText() {
        return driver.findElement(pageTitle).getText();
    }

    // Sorting
    public void selectSortOption(String option) {
        WebElement dropdownElement = wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown));
        Select select = new Select(dropdownElement);
        select.selectByVisibleText(option);
    }

    public WebElement getSortDropdown() {
        return driver.findElement(sortDropdown);
    }

    // Product Actions (Dynamic)
    public List<WebElement> getAllProductCards() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productList));
        return driver.findElements(productList);
    }

    public String getProductNameAtIndex(int index) {
        return getAllProductCards()
                .get(index)
                .findElement(productName)
                .getText();
    }

    public String getProductPriceAtIndex(int index) {
        return getAllProductCards()
                .get(index)
                .findElement(productPrice)
                .getText()
                .replace("$", "");
    }

    public String getFirstProductName() {
        return getProductNameAtIndex(0);
    }

    public String getFirstProductPrice() {
        return getProductPriceAtIndex(0);
    }

    // Add / Remove Buttons
    private String formatProductId(String productName) {
        return productName.toLowerCase()
                .replace(" ", "-")
                .replace("(", "")
                .replace(")", "")
                .replace(".", "")
                .replace("'", "");
    }

    public void addToCart(String productName) {
        String id = "add-to-cart-" + formatProductId(productName);
        wait.until(ExpectedConditions.elementToBeClickable(By.id(id))).click();
    }

    public void removeFromCart(String productName) {
        String id = "remove-" + formatProductId(productName);
        wait.until(ExpectedConditions.elementToBeClickable(By.id(id))).click();
    }

    public boolean isAddButtonVisible(String productName) {
        String id = "add-to-cart-" + formatProductId(productName);
        return driver.findElement(By.id(id)).isDisplayed();
    }

    public boolean isRemoveButtonVisible(String productName) {
        String id = "remove-" + formatProductId(productName);
        return driver.findElement(By.id(id)).isDisplayed();
    }

    // Cart Verification Helpers
    public String getProductNameFromCart() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_item_name"))).getText();
    }

    public String getProductPriceFromCart() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_item_price")))
                .getText()
                .replace("$", "");
    }

    public int getProductQuantityFromCart() {
        String qty = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("cart_quantity"))).getText();
        return Integer.parseInt(qty);
    }
}
