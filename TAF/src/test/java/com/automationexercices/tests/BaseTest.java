package com.automationexercices.tests;

import com.automationexercices.drivers.GUIDriver;
import com.automationexercices.drivers.WebDriverProvider;
import com.automationexercices.utils.dataReader.JsonReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseTest implements WebDriverProvider {
    protected GUIDriver driver;
    protected JsonReader testData;

    public void beforeClass() {
        driver = new GUIDriver();
        testData = new JsonReader("testdata.json");
    }




    @Override
    public WebDriver getWebDriver() {
        return driver.get();
    }
}