package pageObjectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutOverViewPage {

    private WebDriver driver;

    // Constructor
    public CheckOutOverViewPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By title = By.className("title");
    private By paymentInfo = By.xpath("(//div[@class='summary_value_label'])[1]");
    private By shippingInfo = By.xpath("(//div[@class='summary_value_label'])[2]");
    private By itemTotal = By.className("summary_subtotal_label");
    private By tax = By.className("summary_tax_label");
    private By total = By.className("summary_total_label");
    private By cancelButton = By.id("cancel");
    private By finishButton = By.id("finish");

    // Actions
    public String getTitle() {
        return driver.findElement(title).getText();
    }

    public String getPaymentInformation() {
        return driver.findElement(paymentInfo).getText();
    }

    public String getShippingInformation() {
        return driver.findElement(shippingInfo).getText();
    }

    public String getItemTotal() {
        return driver.findElement(itemTotal).getText();
    }

    public String getTax() {
        return driver.findElement(tax).getText();
    }

    public String getTotal() {
        return driver.findElement(total).getText();
    }

    public void clickCancel() {
        driver.findElement(cancelButton).click();
    }

    public void clickFinish() {
        driver.findElement(finishButton).click();
    }
}
