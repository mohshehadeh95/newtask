package tests;

import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.WebDriver;

import java.net.URL;

public class DriverEngine {

    //private static final ThreadLocal<SHAFT.GUI.WebDriver> webDriverTL = new ThreadLocal<>();
    private static final ThreadLocal<AppiumDriver> mobileDriverTL = new ThreadLocal<>();
    private static final ThreadLocal<WebDriver> webTL = new ThreadLocal<>();

    /*  public static void setWeb(SHAFT.GUI.WebDriver driver) {
          webDriverTL.set(driver);
      }
  */
    public static void setMobile(AppiumDriver driver) {
        mobileDriverTL.set(driver);
    }

    public static void setWeb(WebDriver driver) {
        webTL.set(driver);
    }

    public static void quitAll() {
        // if (webDriverTL.get() != null) {
        //     webDriverTL.get().quit();
        //      webDriverTL.remove();
        //  }
        if (webTL.get() != null) {
            webTL.get().quit();
            webTL.remove();
        }
        if (mobileDriverTL.get() != null) {
            mobileDriverTL.get().quit();
            mobileDriverTL.remove();
        }
    }

    public static AppiumDriver createAndroid(String appiumServer, String deviceName, String udid, String appPath) {
        try {
            UiAutomator2Options options = new UiAutomator2Options();
            options.setDeviceName(deviceName);
            options.setUdid(udid);
            options.setApp(appPath);
            return new AndroidDriver(new URL(appiumServer), options);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create Android Driver", e);
        }
    }

    public static AppiumDriver createIOS(String appiumServer, String deviceName, String udid, String appPath) {
        try {
            XCUITestOptions options = new XCUITestOptions();
            options.setDeviceName(deviceName);
            options.setUdid(udid);
            options.setApp(appPath);
            return new IOSDriver(new URL(appiumServer), options);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create iOS Driver", e);
        }
    }
}
