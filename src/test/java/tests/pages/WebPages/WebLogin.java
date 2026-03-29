package tests.pages.WebPages;

import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import tests.commonFunctions;
import tests.pages.MobilePages.LoginApp;

public class WebLogin {
    By username=By.id("usernameField");
    By password=By.id("PasswordField");
    By loginButton=By.id("loginButton");

    private final commonFunctions common = new commonFunctions();
    public SHAFT.GUI.WebDriver driver;
    public WebLogin(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    @Step("enter username")
    public WebLogin enterUserName(String value){
        common.ShaftWebClick(driver,username);
        common.ShaftWebType(driver,username,value);
        return this;
    }

    @Step("click password filed and enter password")
    public WebLogin clickPassword(String value){
        common.ShaftWebClick(driver,password);
        common.ShaftWebType(driver,password,value);
        return this;
    }

    @Step("click login")
    public WebLogin clickLogin(){
        common.ShaftWebClick(driver,loginButton);
        return this;
    }

}
