package Pages;

import Driver.DriverSingleton;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPage {
    private WebDriver driver;
    public CheckOutPage()
    {
        driver = DriverSingleton.getDriver();
        PageFactory.initElements(driver,this);
    }
    @FindBy(css = "#place_order")
    private WebElement proceedButton;


}
