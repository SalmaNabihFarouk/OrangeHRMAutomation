package dashboard;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.JsonReader;

import java.util.List;

public class DashboardTests extends BaseTests {

    @DataProvider(name = "loginData")
    public Object[][] loginDataProvider() {
        return JsonReader.getLoginData();
    }

    @Test(dataProvider = "loginData")
    public void sidebarMenuTest(String username, String password) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        DashboardPage dashboardPage = loginPage.clickLogin();

        List<String> menuItems = dashboardPage.getSidebarMenuItems();
        String[] expectedItems = {"Admin", "PIM", "Leave", "Time", "Recruitment",
                "My Info", "Performance", "Dashboard", "Directory"};

        for (String item : expectedItems) {
            Assert.assertTrue(menuItems.contains(item), "Sidebar should contain: " + item);
        }
    }
}