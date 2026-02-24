package tests.mobileTest;

import tests.BaseTest;
import tests.pages.MobilePages.LoginApp;

public class APP_Login_pass extends BaseTest {
    public void logIn() {
        try {
            new LoginApp(drivers)
                    .clickUserName("testUsername")
                    .clickPassword("testPassword")
                    .clickLogin();
        } catch (Exception exception) {
        }
    }
}
