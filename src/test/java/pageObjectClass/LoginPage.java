package pageObjectClass;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private String username="standard_user";
    private String psw="secret_sauce";
    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    // Locators
    private By userName = By.id("user-name");
    private By password = By.id("password");
    private By loginButton = By.id("login-button");

    // Actions
    public void enterUserName(String name) {
        driver.findElement(userName).clear();
        driver.findElement(userName).sendKeys(name);
    }

    public void enterPassword(String psw) {
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(psw);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    // Dynamic Login Method
    public void login() {
        enterUserName(username);
        enterPassword(psw);
        clickLogin();
    }
}
