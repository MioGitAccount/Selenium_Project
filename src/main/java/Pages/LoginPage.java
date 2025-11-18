package Pages;

import Driver.DriverSingleton;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public LoginPage(){
        driver = DriverSingleton.getDriver();
        PageFactory.initElements(driver,this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    @FindBy(css = "body > div.xoo-el-container.xoo-el-style-popup.xoo-el-popup-active > div.xoo-el-modal > div > div > div.xoo-el-srcont > div > div > div.xoo-el-section.xoo-el-active > div > form > button")
    private WebElement loginButton;
    @FindBy(css = "body > div.xoo-el-container.xoo-el-style-popup.xoo-el-popup-active > div.xoo-el-modal > div > div > div.xoo-el-srcont > div > div > div.xoo-el-section.xoo-el-active > div > form > div.xoo-el-fields-cont > div.xoo-aff-group.xoo-aff-cont-text.one.xoo-aff-cont-required.xoo-el-username_cont > div > input")
    private WebElement userNameInput;
    @FindBy(css = "body > div.xoo-el-container.xoo-el-style-popup.xoo-el-popup-active > div.xoo-el-modal > div > div > div.xoo-el-srcont > div > div > div.xoo-el-section.xoo-el-active > div > form > div.xoo-el-fields-cont > div.xoo-aff-group.xoo-aff-cont-password.one.xoo-aff-cont-required.xoo-el-password_cont > div > input")
    private WebElement passwordInput;

    @FindBy(css = "body > div.xoo-el-container.xoo-el-style-popup.xoo-el-popup-active > div.xoo-el-modal > div > div > div.xoo-el-srcont > div > div > div.xoo-el-section.xoo-el-active > div > div")
    private WebElement incorrectDiv;

    public void logIn(String email, String password){
        userNameInput.sendKeys(email);
        passwordInput.sendKeys(password);
        loginButton.click();

    }

    public String getIncorrectDivText(){
        By locator = By.cssSelector("body > div.xoo-el-container.xoo-el-style-popup.xoo-el-popup-active > div.xoo-el-modal > div > div > div.xoo-el-srcont > div > div > div.xoo-el-section.xoo-el-active > div > div");
        WebElement incorrect = waitForReloadAndInnerHtml(locator);
        return incorrect.getAttribute("innerHTML");
    }
    public WebElement waitForReloadAndInnerHtml(By locator) {
        return wait.until(ExpectedConditions.refreshed(driver1 -> {
            try {
                WebElement element = driver1.findElement(locator);
                String innerHtml = element.getAttribute("innerHTML");
                return (innerHtml != null && !innerHtml.trim().isEmpty()) ? element : null;
            } catch (StaleElementReferenceException e) {
                // Element was stale, retry
                return null;
            }
        }));
    }


}
