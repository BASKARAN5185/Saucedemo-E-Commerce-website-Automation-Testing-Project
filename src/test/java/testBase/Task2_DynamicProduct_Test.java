package testBase;

import org.testng.Assert;
import org.testng.annotations.*;
import baseClass.saucedemo.BaseClass;
import pageObjectClass.LandingPage;
import pageObjectClass.LoginPage;
import utils.SortingDataProvider;
import pageObjectClass.CartPage;

import java.util.*;

public class Task2_DynamicProduct_Test extends BaseClass {
 
    LoginPage loginPage;
    LandingPage landingPage;
    CartPage cartPage;

    @BeforeClass
    public void initPages() {
        landingPage = new LandingPage(driver);
        cartPage = new CartPage(driver);
        loginPage = new LoginPage(driver);
        loginPage.login();

    }
    
    @Test(dataProvider = "nameAZOption", dataProviderClass = SortingDataProvider.class)   
    public void dynamicExtractionAndCartTest(String sortOption) {

        // sort products by Name (A to Z)
        landingPage.selectSortOption(sortOption);

        // extrect names and prices of first three products
        List<Map<String, String>> productList = new ArrayList<>();
        int totalProducts = landingPage.getAllProductCards().size();
        int extractCount = Math.min(3, totalProducts);

        for (int i = 0; i < extractCount; i++) {
            Map<String, String> productMap = new HashMap<>();
            String name = landingPage.getProductNameAtIndex(i);
            String price = landingPage.getProductPriceAtIndex(i);
            productMap.put("name", name);
            productMap.put("price", price);
            productList.add(productMap);
        }

        // find highest priced product among the three
        Map<String, String> highestProduct = productList.stream()
                .max(Comparator.comparingDouble(p -> Double.parseDouble(p.get("price"))))
                .orElseThrow();

        // add highest priced product to cart
        String productNameToAdd = highestProduct.get("name");
        String productPriceToVerify = highestProduct.get("price");
        landingPage.addToCart(productNameToAdd);

        // verify in cart
        landingPage.clickCartIcon();
        Assert.assertEquals(cartPage.getProductName(), productNameToAdd,
                "Product name mismatch in cart!");
        Assert.assertEquals(cartPage.getProductPrice(), productPriceToVerify,
                "Product price mismatch in cart!");
        Assert.assertEquals(cartPage.getProductQty(), "1",
                "Product quantity should be 1 in cart.");
    }
}
