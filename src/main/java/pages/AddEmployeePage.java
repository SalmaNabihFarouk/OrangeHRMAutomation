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
//public class AddEmployeePage {
//
//    private final WebDriver driver;
//
//    private final By firstNameInput = By.name("firstName");
//    private final By lastNameInput = By.name("lastName");
//    private final By saveButton = By.cssSelector("button[type='submit']");
//    private final By firstNameError = By.xpath(
//            "//input[@name='firstName']/ancestor::div[contains(@class,'oxd-input-group')][1]"
//                    + "//span[contains(@class,'oxd-input-field-error-message')]");
//
//    public AddEmployeePage(WebDriver driver) {
//        this.driver = driver;
//    }
//
//    public boolean isUrlContaining(String part) {
//        try {
//            return new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()))
//                    .until(ExpectedConditions.urlContains(part));
//        } catch (TimeoutException e) {
//            return false;
//        }
//    }
//
//    public boolean isFirstNameDisplayed() {
//        return isDisplayed(firstNameInput);
//    }
//
//    public boolean isLastNameDisplayed() {
//        return isDisplayed(lastNameInput);
//    }
//
//    private boolean isDisplayed(By locator) {
//        try {
//            return new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()))
//                    .until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
//        } catch (TimeoutException e) {
//            return false;
//        }
//    }
//    public void enterLastName(String lastName) {
//        new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()))
//                .until(ExpectedConditions.visibilityOfElementLocated(lastNameInput)).sendKeys(lastName);
//    }
//
//    public void clickSave() {
//        new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()))
//                .until(ExpectedConditions.elementToBeClickable(saveButton)).click();
//    }
//
//    public String getFirstNameError() {
//        return new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()))
//                .until(ExpectedConditions.visibilityOfElementLocated(firstNameError)).getText();
//    }
//    public void enterFirstName(String firstName) {
//        new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()))
//                .until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys(firstName);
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

public class AddEmployeePage {

    private final WebDriver driver;

    private final By firstNameInput = By.name("firstName");
    private final By lastNameInput = By.name("lastName");
    private final By saveButton = By.cssSelector("button[type='submit']");
    private final By firstNameError = By.xpath(
            "//input[@name='firstName']/ancestor::div[contains(@class,'oxd-input-group')][1]"
                    + "//span[contains(@class,'oxd-input-field-error-message')]");

    public AddEmployeePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Check URL contains: {part}")
    public boolean isUrlContaining(String part) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()))
                    .until(ExpectedConditions.urlContains(part));
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Check First Name field is displayed")
    public boolean isFirstNameDisplayed() {
        return isDisplayed(firstNameInput);
    }

    @Step("Check Last Name field is displayed")
    public boolean isLastNameDisplayed() {
        return isDisplayed(lastNameInput);
    }

    private boolean isDisplayed(By locator) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Enter last name: {lastName}")
    public void enterLastName(String lastName) {
        new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()))
                .until(ExpectedConditions.visibilityOfElementLocated(lastNameInput)).sendKeys(lastName);
    }

    @Step("Click Save button")
    public void clickSave() {
        new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()))
                .until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    @Step("Get First Name validation error")
    public String getFirstNameError() {
        return new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()))
                .until(ExpectedConditions.visibilityOfElementLocated(firstNameError)).getText();
    }

    @Step("Enter first name: {firstName}")
    public void enterFirstName(String firstName) {
        new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()))
                .until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys(firstName);
    }
}