package tests;

import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;


public class commonFunctions {

    public commonFunctions() {}

    public void mobileClick(AppiumDriver driver,By locator) {
        driver.findElement(locator).click();
    }

    public void mobileType(AppiumDriver driver,By locator, String text) {
        driver.findElement(locator).sendKeys(text);
    }

    public void ShaftWebClick(SHAFT.GUI.WebDriver driver,By locator){
        driver.element().click(locator);
    }

    public void ShaftWebType(SHAFT.GUI.WebDriver driver,By locator,String text){
        driver.element().type(locator,text);
    }

    public void JSWebClick(SHAFT.GUI.WebDriver driver,By element){
        JavascriptExecutor js = (JavascriptExecutor) driver.getDriver();
        js.executeScript("arguments[0].click();", element);
    }

    public void webDriverClick(WebDriver driver,By element){
        driver.findElement(element).click();
    }

    public void webDriverType(WebDriver driver,By element,String text) {
        driver.findElement(element).sendKeys(text);
    }
}
