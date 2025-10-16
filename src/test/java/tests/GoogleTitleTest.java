package tests;

import com.framework.base.BaseTest;
import com.framework.base.DriverFactory;
import com.framework.reporting.ExtentLogger;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GoogleTitleTest extends BaseTest {

    @Test
    public void verifyGoogleTitle() {
        ExtentLogger.info("Navigating to Google homepage");

        // open google
        DriverFactory.getDriver().get("https://www.google.com");

        String title = DriverFactory.getDriver().getTitle();
        ExtentLogger.info("Fetched page title: " + title);

        // verify title
        Assert.assertTrue(title.contains("Google"),
                "Expected title to contain 'Google' but got: " + title);

        ExtentLogger.pass("Verified Google title successfull");

    }
}
