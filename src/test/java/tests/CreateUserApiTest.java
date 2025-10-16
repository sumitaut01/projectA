package tests;

import com.framework.base.BaseApiTest;
import com.framework.api.ApiResponse;
import com.framework.reporting.ExtentLogger;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CreateUserApiTest extends BaseApiTest {

    @Test
    public void createUserViaApi() {
        JSONObject p = new JSONObject();
        p.put("name","morpheus");
        p.put("job","leader");
        ApiResponse r = apiClient.withBody(p).post("/users");
        ExtentLogger.info("API response: " + r.getBodyAsString());
        Assert.assertEquals(r.getStatusCode(), 201);
        ExtentLogger.pass("User created via API");
    }
}
