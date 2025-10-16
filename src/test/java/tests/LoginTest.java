package tests;

import com.framework.base.BaseTest;
import com.projectA.pages.LoginPage;
import com.framework.reporting.ExtentLogger;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void loginWithValidUser() {
        ExtentLogger.info("Starting UI login test");
        LoginPage page = new LoginPage();
        page.enterUsername("admin");
        page.enterPassword("admin123");
        page.clickLogin();
        Assert.assertTrue(page.isLoginSuccessful());
        ExtentLogger.pass("Login validated successfully");
    }
}
