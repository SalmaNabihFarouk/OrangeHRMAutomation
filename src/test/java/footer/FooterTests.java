package footer;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.FooterPage;
import pages.LoginPage;
import utils.JsonReader;

public class FooterTests extends BaseTests {

    @DataProvider(name = "loginData")
    public Object[][] loginDataProvider() {
        return JsonReader.getLoginData();
    }

    @Test(dataProvider = "loginData")
    public void footerBrandingLinkTest(String username, String password) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        DashboardPage dashboardPage = loginPage.clickLogin();

        FooterPage footerPage = new FooterPage(getDriver());
        footerPage.scrollToFooter();

        Assert.assertTrue(footerPage.getFooterText().contains("OrangeHRM, Inc"),
                "Footer should contain 'OrangeHRM, Inc'");

        footerPage.clickOrangeHrmLink();
        footerPage.switchToNewTab();

        Assert.assertTrue(footerPage.isUrlContaining("orangehrm.com"),
                "New tab URL should contain orangehrm.com");
    }
}