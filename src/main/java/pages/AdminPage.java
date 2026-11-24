//package pages;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import utils.ConfigReader;
//
//import java.time.Duration;
//
//public class AdminPage {
//
//    private final WebDriver driver;
//
//    private final By userManagementMenu = By.xpath("//span[normalize-space()='User Management']");
//    private final By usersOption = By.xpath("//a[normalize-space()='Users']");
//    private final By addButton = By.xpath("//button[normalize-space()='Add']");
//
//    public AdminPage(WebDriver driver) {
//        this.driver = driver;
//    }
//
//    private WebDriverWait getWait() {
//        return new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
//    }
//
//    public void openUsers() {
//        getWait().until(ExpectedConditions.elementToBeClickable(userManagementMenu)).click();
//        getWait().until(ExpectedConditions.elementToBeClickable(usersOption)).click();
//    }
//
//    public AddUserPage clickAdd() {
//        getWait().until(ExpectedConditions.elementToBeClickable(addButton)).click();
//        return new AddUserPage(driver);
//    }
//}
package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

public class AdminPage {

    private final WebDriver driver;

    private final By userManagementMenu = By.xpath("//span[normalize-space()='User Management']");
    private final By addButton = By.xpath("//button[normalize-space()='Add']");
    private final By pageHeader = By.xpath("//h5[normalize-space()='System Users']");
    private final By usersOption = By.xpath("//a[@role='menuitem' and normalize-space()='Users']");
    public AdminPage(WebDriver driver) {
        this.driver = driver;
    }

    private WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
    }

    @Step("Open User Management > Users")
    public void openUsers() {
        getWait().until(ExpectedConditions.visibilityOfElementLocated(pageHeader));
        getWait().until(ExpectedConditions.elementToBeClickable(userManagementMenu)).click();
        getWait().until(ExpectedConditions.elementToBeClickable(usersOption)).click();
    }

    @Step("Click Add button")
    public AddUserPage clickAdd() {
        getWait().until(ExpectedConditions.elementToBeClickable(addButton)).click();
        return new AddUserPage(driver);
    }
}