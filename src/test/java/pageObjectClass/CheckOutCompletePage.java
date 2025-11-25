package pageObjectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutCompletePage {

    private WebDriver driver;

    // Constructor
    public CheckOutCompletePage(WebDriver driver) {
        this.driver = driver;
    }

    // Webelements
    private By title = By.className("title");
    private By tickIcon = By.className("pony_express");
    private By thanksMessage = By.className("complete-header");
    private By completeText = By.className("complete-text");
    private By backHomeButton = By.id("back-to-products");

    // Actions
    public String getTitle() {
        return driver.findElement(title).getText();
    }

    public boolean isTickIconDisplayed() {
        return driver.findElement(tickIcon).isDisplayed();
    }

    public String getThanksMessage() {
        return driver.findElement(thanksMessage).getText();
    }

    public String getCompleteText() {
        return driver.findElement(completeText).getText();
    }

    public void clickBackHome() {
        driver.findElement(backHomeButton).click();
    }
}
