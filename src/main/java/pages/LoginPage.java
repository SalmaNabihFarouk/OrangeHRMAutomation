//package pages;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import utils.ConfigReader;
//
//import java.time.Duration;
//import java.util.ArrayList;
//import java.util.List;
//
//public class LoginPage {
//
//    private WebDriver driver;
//
//    private By usernameInput   = By.name("username");
//    private By passwordInput   = By.name("password");
//    private By loginButton     = By.cssSelector("button[type='submit']");
//    private By AlertMessage    = By.cssSelector("p.oxd-text.oxd-text--p.oxd-alert-content-text");
//    private By requiredMessage = By.cssSelector("span.oxd-input-field-error-message");
//
//    public LoginPage(WebDriver driver) {
//        this.driver = driver;
//    }
//
//    public void enterUsername(String username) {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput)).sendKeys(username);
//    }
//
//    public void enterPassword(String password) {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).sendKeys(password);
//    }
//
//    public DashboardPage clickLogin() {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
//        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
//        return new DashboardPage(driver);
//    }
//
//    public String getErrorMesage() {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(AlertMessage)).getText();
//    }
//
//    public List<String> getRequiredMessages() {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
//        List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(requiredMessage));
//
//        List<String> texts = new ArrayList<>();
//        for (WebElement element : elements) {
//            texts.add(element.getText());
//        }
//        return texts;
//    }
//}

package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class LoginPage {

    private WebDriver driver;

    private By usernameInput   = By.name("username");
    private By passwordInput   = By.name("password");
    private By loginButton     = By.cssSelector("button[type='submit']");
    private By AlertMessage    = By.cssSelector("p.oxd-text.oxd-text--p.oxd-alert-content-text");
    private By requiredMessage = By.cssSelector("span.oxd-input-field-error-message");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Enter username: {username}")
    public void enterUsername(String username) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput)).sendKeys(username);
    }

    @Step("Enter password")
    public void enterPassword(String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).sendKeys(password);
    }

    @Step("Click Login button")
    public DashboardPage clickLogin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        return new DashboardPage(driver);
    }

    @Step("Get login error message")
    public String getErrorMesage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(AlertMessage)).getText();
    }

    @Step("Get 'Required' validation messages")
    public List<String> getRequiredMessages() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
        List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(requiredMessage));

        List<String> texts = new ArrayList<>();
        for (WebElement element : elements) {
            texts.add(element.getText());
        }
        return texts;
    }
}