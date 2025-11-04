package org.example;


import Driver.DriverSingleton;
import Pages.HomePage;
import Pages.LoginPage;
import Util.FrameworkProperties;
import org.openqa.selenium.WebDriver;

import java.nio.file.WatchEvent;

public class Main {
    public static void main(String[] args) {
        FrameworkProperties frameworkProperties = new FrameworkProperties();
        DriverSingleton driverSingleton = DriverSingleton.getInstance(frameworkProperties.getProperty("browser"));
        WebDriver driver = DriverSingleton.getDriver();
        driver.get("https://bitheap.tech");

        HomePage homePage = new HomePage();
        LoginPage loginPage = new LoginPage();

        homePage.clickLogIn();
        loginPage.logIn("Mio","Mio123");
        //new

    }
}