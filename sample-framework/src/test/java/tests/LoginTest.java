package tests;

import base.BaseTest;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import listeners.RetryAnalyzer;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

import java.io.File;
import java.io.IOException;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginUsers")
    public Object[][] loginUsers() throws IOException {
        JsonNode users = new ObjectMapper()
                .readTree(new File("src/test/resources/testdata/users.json"))
                .path("users");
        Object[][] data = new Object[users.size()][3];
        for (int i = 0; i < users.size(); i++) {
            data[i][0] = users.get(i).path("username").asText();
            data[i][1] = users.get(i).path("password").asText();
            data[i][2] = users.get(i).path("expected").asBoolean();
        }
        return data;
    }

    @Test(dataProvider = "loginUsers", groups = {"smoke", "regression"},
          retryAnalyzer = RetryAnalyzer.class)
    public void loginScenarios(String username, String password, boolean expected) {
        LoginPage loginPage = new LoginPage(BaseTest.getPage()).open();

        if (expected) {
            InventoryPage inventory = loginPage.login(username, password);
            assertThat(BaseTest.getPage()).hasURL("https://www.saucedemo.com/inventory.html");
            Assert.assertEquals(inventory.getTitle(), "Products");
        } else {
            String error = loginPage.loginExpectingFailure(username, password);
            Assert.assertTrue(error.contains("locked out"),
                    "Expected locked-out error but got: " + error);
        }
    }

    @Test(groups = {"smoke"})
    public void loginPageLoads() {
        new LoginPage(BaseTest.getPage()).open();
        assertThat(BaseTest.getPage()).hasTitle("Swag Labs");
        assertThat(BaseTest.getPage().getByText("Login")).isVisible();
    }
}
