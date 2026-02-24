package tests;

import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import tests.pages.MobilePages.LoginApp;

import java.io.FileInputStream;
import java.util.Properties;


public class BaseTest {

    public static SHAFT.GUI.WebDriver driver;
    public static AppiumDriver drivers;
    public static WebDriver webDriver;
    static String propFilePath = System.getProperty("user.dir") + "/resources/config.properties";
    public static String AndroidAppPath;
    public static String AndroidDeviceName;
    public static String androidDeviceUUID;
    public static String appium_server;
    public static String WebURL;
    public static String Browser;
    public static String IOSAppPath;
    public static String IOSDeviceName;
    public static String IOSDeviceUUID;

    LoginApp loginApp = new LoginApp(drivers);
    protected static Properties properties = new Properties();

    static {
        try (FileInputStream in = new FileInputStream(propFilePath)) {
            properties.load(in);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config file");
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    @Parameters({"Env", "username", "password", "login"})
    @BeforeClass
    public void beforeClass(String Env, String username, String password, String login) {
        configFile(Env);
        setDriver(Env);
        if (Env.equalsIgnoreCase("Android") && login.equalsIgnoreCase("true")) {
            loginApp.clickUserName(username);
            loginApp.clickPassword(password);
            loginApp.clickLogin();
        }
    }

    public void configFile(String type) {
        if (type.equalsIgnoreCase("Android")) {
            AndroidAppPath = getProperty("AndroidAppPath");
            AndroidDeviceName = getProperty("AndroidDeviceName");
            androidDeviceUUID = getProperty("androidDeviceUUID");
            appium_server = getProperty("appium.server");
        } else if (type.equalsIgnoreCase("web")) {
            WebURL = getProperty("WebURL");
            Browser = getProperty("Browser");
        } else if (type.equalsIgnoreCase("IOS")) {
            IOSAppPath = getProperty("IOSAppPath");
            IOSDeviceName = getProperty("IOSDeviceName");
            IOSDeviceUUID = getProperty("IOSDeviceUUID");
            appium_server = getProperty("appium.server");
        }
    }


    private void setDriver(String type) {
        /*if (type.equalsIgnoreCase("web")) {
            System.setProperty("browser.type", Browser);
            System.setProperty("browser.windowMaximize", "true");
            SHAFT.GUI.WebDriver shaftDriver = new SHAFT.GUI.WebDriver();
            DriverEngine.setWeb(shaftDriver);
            shaftDriver.browser().navigateToURL(WebURL);

        }
        */
        if (type.equalsIgnoreCase("web")) {

            if (Browser.equalsIgnoreCase("chrome")) {
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--start-maximized");
                webDriver = new ChromeDriver(options);

            } else if (Browser.equalsIgnoreCase("edge")) {
                WebDriverManager.edgedriver().setup();
                EdgeOptions options = new EdgeOptions();
                options.addArguments("--start-maximized");
                webDriver = new EdgeDriver(options);

            }

            DriverEngine.setWeb(webDriver);

            if (WebURL != null && !WebURL.isEmpty()) {
                webDriver.get(WebURL);
            } else if (type.equalsIgnoreCase("Android")) {


                String appFullPath = AndroidAppPath;
                AppiumDriver mobile = DriverEngine.createAndroid(
                        appium_server, AndroidDeviceName, androidDeviceUUID, appFullPath
                );
                DriverEngine.setMobile(mobile);

            } else if (type.equalsIgnoreCase("IOS")) {

                String appFullPath = IOSAppPath;
                AppiumDriver mobile = DriverEngine.createIOS(
                        appium_server, IOSDeviceName, IOSDeviceUUID, appFullPath
                );
                DriverEngine.setMobile(mobile);
            }
        }
    }

    @Parameters("Env")
    @AfterClass
    public void afterClass() {
        /* over here based on the env we we will add a function that will work based on env
        if its a app it will return to the home page  it will return to the homepage what ever the env is
         */
    }

    @AfterSuite(alwaysRun = true)
    public void AfterSuite() {
        DriverEngine.quitAll();
    }
}
