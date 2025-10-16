package tests;

import com.framework.base.BaseTest;
import com.framework.api.ApiClient;
import com.framework.api.ApiResponse;
import com.framework.utils.DBUtil;
import com.framework.reporting.ExtentLogger;
import com.projectA.pages.LoginPage;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;
import java.util.Map;

public class HybridUserTest extends BaseTest {

    @Test
    public void createUserApiThenLoginUI() {
        ApiClient api = new ApiClient();
        JSONObject p = new JSONObject();
        p.put("name","hybrid_user");
        p.put("job","tester");
        ApiResponse res = api.withBody(p).post("/users");
        Assert.assertEquals(res.getStatusCode(), 201);
        ExtentLogger.pass("API user created");

        // DB check (sample, depends on your DB)
        List<Map<String,Object>> rows = DBUtil.executeSelectQuery("SELECT 1 as col");
        Assert.assertFalse(rows.isEmpty());
        ExtentLogger.pass("DB returned rows");

        // UI login (sample)
        LoginPage page = new LoginPage();
        page.enterUsername("hybrid_user");
        page.enterPassword("password");
        page.clickLogin();
        Assert.assertTrue(page.isLoginSuccessful());
        ExtentLogger.pass("UI login successful for hybrid user");
    }
}
