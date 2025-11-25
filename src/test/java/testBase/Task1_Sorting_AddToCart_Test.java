package testBase;

import org.testng.Assert;
import org.testng.annotations.*;
import baseClass.saucedemo.BaseClass;
import pageObjectClass.LandingPage;
import pageObjectClass.LoginPage;
import utils.SortingDataProvider;
import pageObjectClass.CartPage;

public class Task1_Sorting_AddToCart_Test extends BaseClass {

    private LoginPage loginPage;
    private LandingPage landingPage;
    private CartPage cartPage;

    @BeforeClass
    public void initPages() {
        landingPage = new LandingPage(driver);
        cartPage = new CartPage(driver);
        loginPage = new LoginPage(driver);
        // Login dynamically using credentials from LoginPage
        loginPage.login();
    }

    @BeforeMethod
    public void navigateToProductsPage() {
        // Navigate to products page before each test
        driver.get("https://www.saucedemo.com/inventory.html");
    }

    
    @Test(dataProvider = "sortingOptions", dataProviderClass = SortingDataProvider.class)
    public void verifySortingAndAddToCart(String sortOption) {

        // sort products
        landingPage.selectSortOption(sortOption);

        // Get first product details
        String firstProductName = landingPage.getFirstProductName();
        String firstProductPrice = landingPage.getFirstProductPrice();

        // Add first product to cart
        landingPage.addToCart(firstProductName);

        // Go to cart
        landingPage.clickCartIcon();

        // Verify cart details
        String cartProductName = cartPage.getProductName();
        String cartProductPrice = cartPage.getProductPrice();
        String cartProductQty = cartPage.getProductQty();

        Assert.assertEquals(cartProductName, firstProductName,
                "Product name mismatch! Expected: " + firstProductName + " but found: " + cartProductName);

        Assert.assertEquals(cartProductPrice, firstProductPrice,
                "Product price mismatch! Expected: " + firstProductPrice + " but found: " + cartProductPrice);

        Assert.assertEquals(cartProductQty, "1",
                "Product quantity should be 1 for: " + firstProductName);

        // Remove product from cart
        cartPage.clickRemove();
        
    }
}
