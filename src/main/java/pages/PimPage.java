//package pages;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.TimeoutException;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import utils.ConfigReader;
//
//import java.time.Duration;
//
//public class PimPage {
//    private WebDriver driver;
//    private By employeeNameInput = By.xpath("//label[normalize-space()='Employee Name']/ancestor::div[contains(@class,'oxd-input-group')]//input");    private By searchButton   = By.cssSelector("button[type='submit']");
//    private By resultsTable = By.cssSelector("div.orangehrm-employee-list");
//    private  By noRecordsMessage = By.xpath("//span[normalize-space()='No Records Found']");
//    private  By addEmployeeTab = By.xpath("//a[normalize-space()='Add Employee']");
//    private final By pageHeader = By.xpath("//h5[normalize-space()='Employee Information']");
//    private final By filterToggle = By.xpath("//div[contains(@class,'oxd-table-filter-header-options')]//button");
//    //    public void enterEmployeeName(String name) {
////        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
////        wait.until(ExpectedConditions.visibilityOfElementLocated(employeeNameInput)).sendKeys(name);
//public void enterEmployeeName(String name) {
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
//    wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeader));
//
//    if (driver.findElements(employeeNameInput)
//            .stream().noneMatch(element -> element.isDisplayed())) {
//
//        wait.until(ExpectedConditions.elementToBeClickable(filterToggle)).click();
//    }
//    wait.until(ExpectedConditions.visibilityOfElementLocated(employeeNameInput)).sendKeys(name);
//}
//    public boolean isNoRecordsFoundDisplayed() {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
//        try {
//            return wait.until(ExpectedConditions.visibilityOfElementLocated(noRecordsMessage)).isDisplayed();
//        } catch (TimeoutException e) {
//            return false;
//        }
//    }
//
//    public void clickSearch() {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
//        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
//    }
//
//    public boolean isEmployeeInResults(String name) {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
//        try {
//            return wait.until(ExpectedConditions.textToBePresentInElementLocated(resultsTable, name));
//        } catch (TimeoutException e) {
//            return false;
//        }
//    }
//    public PimPage(WebDriver driver) {
//        this.driver = driver;
//    }
//
//    public AddEmployeePage clickAddEmployee() {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
//        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeTab)).click();
//        return new AddEmployeePage(driver);
//    }
//
//}
package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

public class PimPage {
    private WebDriver driver;
    private By employeeNameInput = By.xpath("//label[normalize-space()='Employee Name']/ancestor::div[contains(@class,'oxd-input-group')]//input");
    private By searchButton = By.cssSelector("button[type='submit']");
    private By resultsTable = By.cssSelector("div.orangehrm-employee-list");
    private By noRecordsMessage = By.xpath("//span[normalize-space()='No Records Found']");
    private By addEmployeeTab = By.xpath("//a[normalize-space()='Add Employee']");
    private final By pageHeader = By.xpath("//h5[normalize-space()='Employee Information']");
    private final By filterToggle = By.xpath("//div[contains(@class,'oxd-table-filter-header-options')]//button");

    public PimPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Enter employee name: {name}")
    public void enterEmployeeName(String name) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeader));

        if (driver.findElements(employeeNameInput)
                .stream().noneMatch(element -> element.isDisplayed())) {

            wait.until(ExpectedConditions.elementToBeClickable(filterToggle)).click();
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(employeeNameInput)).sendKeys(name);
    }

    @Step("Click Search button")
    public void clickSearch() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    @Step("Check employee is in results: {name}")
    public boolean isEmployeeInResults(String name) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
        try {
            return wait.until(ExpectedConditions.textToBePresentInElementLocated(resultsTable, name));
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Check 'No Records Found' is displayed")
    public boolean isNoRecordsFoundDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(noRecordsMessage)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Click Add Employee tab")
    public AddEmployeePage clickAddEmployee() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeTab)).click();
        return new AddEmployeePage(driver);
    }
}