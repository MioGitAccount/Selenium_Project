package Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FireFox implements DriverType{
    @Override
    public WebDriver setWebDriver() {
        System.setProperty("webdriver.gecko.driver","src/main/resources/geckodriver.exe");
        return new FirefoxDriver();
    }
}
