package Driver;

import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class DriverSingleton {
    private static  DriverSingleton instance = null;
    private static WebDriver driver;

    private DriverSingleton(String driverName){
        instantiate(driverName);
    }
    public WebDriver instantiate(String driverName){

        DriverType driverType = DriverChooser.chooseDriver(driverName);
        driver = driverType.setWebDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        return driver;
    }
    public static DriverSingleton getInstance(String driverName){
        if(instance == null)
        {
            instance = new DriverSingleton(driverName);
        }
        return  instance;
    }
    public static void closeObjectInstance(){
        instance = null;
        driver.close();
    }
    public static WebDriver getDriver(){
        return driver;
    }
}
