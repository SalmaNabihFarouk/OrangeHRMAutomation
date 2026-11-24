package admin;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.*;
import utils.JsonReader;

public class AdminTests extends BaseTests {

    @DataProvider(name = "loginData")
    public Object[][] loginDataProvider() {
        return JsonReader.getLoginData();
    }

    @Test(dataProvider = "loginData")
    public void addUserFormFieldsTest(String username, String password) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        DashboardPage dashboardPage = loginPage.clickLogin();

        AdminPage adminPage = dashboardPage.clickAdmin();
        adminPage.openUsers();
        AddUserPage addUserPage = adminPage.clickAdd();

        Assert.assertTrue(addUserPage.isFieldDisplayed("User Role"), "User Role should be displayed");
        Assert.assertTrue(addUserPage.isFieldDisplayed("Employee Name"), "Employee Name should be displayed");
        Assert.assertTrue(addUserPage.isFieldDisplayed("Username"), "Username should be displayed");
        Assert.assertTrue(addUserPage.isFieldDisplayed("Password"), "Password should be displayed");
    }
}