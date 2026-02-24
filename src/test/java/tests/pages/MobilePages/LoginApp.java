package tests.pages.MobilePages;

import io.appium.java_client.AppiumDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import tests.commonFunctions;

public class LoginApp {


    By username=By.id("usernameField");
    By password=By.id("PasswordField");
    By loginButton=By.id("loginButton");

    private AppiumDriver driver;
    private final commonFunctions common = new commonFunctions();

    public LoginApp(AppiumDriver driver) {
        this.driver = driver;
    }

    @Step("click userName filed and enter user")
    public LoginApp clickUserName(String value){
        common.mobileClick(driver,username);
        common.mobileType(driver,username,value);
        return this;
    }

    @Step("click password filed and enter password")
    public LoginApp clickPassword(String value){
        common.mobileClick(driver,password);
        common.mobileType(driver,password,value);
        return this;
    }

    @Step("click login")
    public LoginApp clickLogin(){
        common.mobileClick(driver,loginButton);
        return this;
    }

}
