
package login;
import base.BaseTests;
import pages.DashboardPage;
import pages.LoginPage;

import utils.ConfigReader;
import utils.JsonReader;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

public class LoginTests extends BaseTests {

    @DataProvider(name = "loginData")
    public Object[][] loginDataProvider() {
        return JsonReader.getLoginData();
    }
    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginDataProvider() {
        return JsonReader.getInvalidLoginData();
    }

    @Test(dataProvider = "loginData")
    public void validLoginTest(String username, String password) {



        // 2. Enter username and password
        LoginPage loginPage = new LoginPage(getDriver());
       DashboardPage  dashboardPage= new DashboardPage(getDriver());

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);

        // 3. Click Login
        loginPage.clickLogin();

        // 4. Assert URL contains /dashboard/index
        Assert.assertTrue(
                getDriver().getCurrentUrl().contains("/dashboard/index"),
                "Dashboard URL was not displayed"
        );

        Assert.assertTrue(dashboardPage.isDashboardHeaderDisplayed(),
                "Dashboard header should be displayed");    }
    @Test(dataProvider = "invalidLoginData")
    public void invalidLoginTest(String username, String password) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
        Assert.assertTrue(
                loginPage.getErrorMesage().contains("Invalid credentials"),
                "Error message should contain 'Invalid credentials'"
        );
    }
    @Test
    public void emptyFieldsLoginTest() {

        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.clickLogin();

        List<String> messages = loginPage.getRequiredMessages();

        Assert.assertEquals(messages.size(), 2,
                "Two 'Required' messages should appear (one under each field)");

        for (String message : messages) {
            Assert.assertTrue(
                    message.contains("Required"),
                    "Validation message should contain 'Required'"
            );
        }
    }
}
