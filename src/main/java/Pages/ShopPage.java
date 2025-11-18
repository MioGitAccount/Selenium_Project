package Pages;

import Driver.DriverSingleton;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ShopPage {
    WebDriver driver;
    @FindBy(css ="#main > ul > li:nth-child(1) > a.button")
    private WebElement addButton;

    @FindBy(css ="body > nav > div.wb4wp-wrapper > div.wb4wp-right > div > a > span")
    private WebElement numberOfBooks;

    @FindBy(css ="body > nav > div.wb4wp-wrapper > div.wb4wp-right > div > a")
    private WebElement cartButton;

    public ShopPage()
    {
        driver = DriverSingleton.getDriver();
        PageFactory.initElements(driver,this);
    }
    public void addFirstElementToCart(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(addButton));
        addButton.click();

        if(numberOfBooks.getText().contains("1"))
            System.out.println("Cart is updated");
        else {
            System.out.println("Cart is not updated");
        }
    }
    public void proceedToPay(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(cartButton));
        cartButton.click();
    }
}
