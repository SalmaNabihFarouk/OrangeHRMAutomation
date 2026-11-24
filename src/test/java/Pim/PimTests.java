package Pim;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.*;
import utils.JsonReader;

public class PimTests extends BaseTests {

    @Test(dataProvider = "newEmployeeData")
    public void searchEmployeeTest(String username, String password, String firstName, String lastName) {

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        DashboardPage dashboardPage = loginPage.clickLogin();

        PimPage pimPage = dashboardPage.clickPim();
        AddEmployeePage addEmployeePage = pimPage.clickAddEmployee();
        addEmployeePage.enterFirstName(firstName);
        addEmployeePage.enterLastName(lastName);
        addEmployeePage.clickSave();

        PersonalDetailsPage personalDetailsPage = new PersonalDetailsPage(getDriver());
        Assert.assertTrue(personalDetailsPage.isUrlContaining("/pim/viewPersonalDetails"),
                "Employee should be saved before searching");

        pimPage = personalDetailsPage.clickEmployeeList();

        pimPage.enterEmployeeName(firstName + " " + lastName);
        pimPage.clickSearch();

        Assert.assertTrue(pimPage.isEmployeeInResults(firstName),
                "Results table should contain first name: " + firstName);
        Assert.assertTrue(pimPage.isEmployeeInResults(lastName),
                "Results table should contain last name: " + lastName);
    }

    @DataProvider(name = "invalidEmployeeData")
    public Object[][] invalidEmployeeDataProvider() {
        return JsonReader.getInvalidEmployeeSearchData();
    }

    @Test(dataProvider = "invalidEmployeeData")
    public void searchNonExistingEmployeeTest(String username, String password, String employeeName) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        DashboardPage dashboardPage = loginPage.clickLogin();
        PimPage pimPage = dashboardPage.clickPim();
        pimPage.enterEmployeeName(employeeName);
        pimPage.clickSearch();
        Assert.assertTrue(pimPage.isNoRecordsFoundDisplayed(),
                "'No Records Found' should be displayed for: " + employeeName);
    }

    @DataProvider(name = "loginData")
    public Object[][] loginDataProvider() {
        return JsonReader.getLoginData();
    }

    @Test(dataProvider = "loginData")
    public void openAddEmployeePageTest(String username, String password) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        DashboardPage dashboardPage = loginPage.clickLogin();
        PimPage pimPage = dashboardPage.clickPim();
        AddEmployeePage addEmployeePage = pimPage.clickAddEmployee();

        Assert.assertTrue(addEmployeePage.isUrlContaining("/pim/addEmployee"),
                "URL should contain /pim/addEmployee");
        Assert.assertTrue(addEmployeePage.isFirstNameDisplayed(), "First Name should be displayed");
        Assert.assertTrue(addEmployeePage.isLastNameDisplayed(), "Last Name should be displayed");
    }

    @DataProvider(name = "lastNameData")
    public Object[][] lastNameDataProvider() {
        return JsonReader.getLastNameData();
    }

    @Test(dataProvider = "lastNameData")
    public void addEmployeeWithoutFirstNameTest(String username, String password, String lastName) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        DashboardPage dashboardPage = loginPage.clickLogin();
        PimPage pimPage = dashboardPage.clickPim();
        AddEmployeePage addEmployeePage = pimPage.clickAddEmployee();

        addEmployeePage.enterLastName(lastName);
        addEmployeePage.clickSave();

        Assert.assertEquals(addEmployeePage.getFirstNameError(), "Required",
                "First Name should show 'Required'");
    }

    @DataProvider(name = "newEmployeeData")
    public Object[][] newEmployeeDataProvider() {
        return JsonReader.getNewEmployeeData();
    }

    @Test(dataProvider = "newEmployeeData")
    public void addNewEmployeeTest(String username, String password, String firstName, String lastName) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        DashboardPage dashboardPage = loginPage.clickLogin();
        PimPage pimPage = dashboardPage.clickPim();
        AddEmployeePage addEmployeePage = pimPage.clickAddEmployee();

        addEmployeePage.enterFirstName(firstName);
        addEmployeePage.enterLastName(lastName);
        addEmployeePage.clickSave();

        PersonalDetailsPage personalDetailsPage = new PersonalDetailsPage(getDriver());
        Assert.assertTrue(personalDetailsPage.isUrlContaining("/pim/viewPersonalDetails"),
                "Personal Details page should open");
        Assert.assertTrue(personalDetailsPage.isPersonalDetailsHeaderDisplayed(),
                "'Personal Details' header should be displayed");

        pimPage = personalDetailsPage.clickEmployeeList();
        pimPage.enterEmployeeName(firstName + " " + lastName);
        pimPage.clickSearch();

        Assert.assertTrue(pimPage.isEmployeeInResults(firstName),
                "First name should appear in results: " + firstName);
        Assert.assertTrue(pimPage.isEmployeeInResults(lastName),
                "Last name should appear in results: " + lastName);
    }
}