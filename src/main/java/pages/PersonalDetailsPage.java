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
//public class PersonalDetailsPage {
//
//    private final WebDriver driver;
//
//    private final By personalDetailsHeader = By.xpath("//h6[normalize-space()='Personal Details']");
//    private final By employeeListTab = By.xpath("//a[normalize-space()='Employee List']");
//
//    public PersonalDetailsPage(WebDriver driver) {
//        this.driver = driver;
//    }
//
//    private WebDriverWait getWait() {
//        return new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
//    }
//
//    public boolean isUrlContaining(String part) {
//        try {
//            return getWait().until(ExpectedConditions.urlContains(part));
//        } catch (TimeoutException e) {
//            return false;
//        }
//    }
//
//    public boolean isPersonalDetailsHeaderDisplayed() {
//        try {
//            return getWait().until(ExpectedConditions.visibilityOfElementLocated(personalDetailsHeader)).isDisplayed();
//        } catch (TimeoutException e) {
//            return false;
//        }
//    }
//
//    public PimPage clickEmployeeList() {
//        getWait().until(ExpectedConditions.elementToBeClickable(employeeListTab)).click();
//        return new PimPage(driver);
//    }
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

public class PersonalDetailsPage {

    private final WebDriver driver;

    private final By personalDetailsHeader = By.xpath("//h6[normalize-space()='Personal Details']");
    private final By employeeListTab = By.xpath("//a[normalize-space()='Employee List']");

    public PersonalDetailsPage(WebDriver driver) {
        this.driver = driver;
    }

    private WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
    }

    @Step("Check URL contains: {part}")
    public boolean isUrlContaining(String part) {
        try {
            return getWait().until(ExpectedConditions.urlContains(part));
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Check 'Personal Details' header is displayed")
    public boolean isPersonalDetailsHeaderDisplayed() {
        try {
            return getWait().until(ExpectedConditions.visibilityOfElementLocated(personalDetailsHeader)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Open Employee List tab")
    public PimPage clickEmployeeList() {
        getWait().until(ExpectedConditions.elementToBeClickable(employeeListTab)).click();
        return new PimPage(driver);
    }
}