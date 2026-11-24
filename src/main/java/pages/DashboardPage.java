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
//public class DashboardPage {
//    private WebDriver driver;
//    private By dashboardHeader = By.xpath("//h6[normalize-space()='Dashboard']");
//    private By pimMenu = By.xpath("//span[normalize-space()='PIM']");
//    private  By adminMenu = By.xpath("//span[normalize-space()='Admin']");
//    private final By sidebarItems = By.cssSelector("span.oxd-main-menu-item--name");
//
//    public DashboardPage(WebDriver driver) {
//        this.driver = driver;
//    }
//    public boolean isDashboardHeaderDisplayed() {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
//        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeader));
//        return header.isDisplayed();
//    }
//    public PimPage clickPim() {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
//        wait.until(ExpectedConditions.elementToBeClickable(pimMenu)).click();
//        return new PimPage(driver);
//    }
//
//    public AdminPage clickAdmin() {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
//        wait.until(ExpectedConditions.elementToBeClickable(adminMenu)).click();
//        wait.until(ExpectedConditions.urlContains("/admin"));
//        return new AdminPage(driver);
//    }
//
//    public List<String> getSidebarMenuItems() {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
//        List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(sidebarItems));
//        List<String> names = new ArrayList<>();
//        for (WebElement element : elements) {
//            names.add(element.getText());
//        }
//        return names;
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

public class DashboardPage {
    private WebDriver driver;
    private By dashboardHeader = By.xpath("//h6[normalize-space()='Dashboard']");
    private By pimMenu = By.xpath("//span[normalize-space()='PIM']");
    private  By adminMenu = By.xpath("//span[normalize-space()='Admin']");
    private final By sidebarItems = By.cssSelector("span.oxd-main-menu-item--name");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Check Dashboard header is displayed")
    public boolean isDashboardHeaderDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeader));
        return header.isDisplayed();
    }

    @Step("Open PIM menu")
    public PimPage clickPim() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
        wait.until(ExpectedConditions.elementToBeClickable(pimMenu)).click();
        return new PimPage(driver);
    }

    @Step("Open Admin menu")
    public AdminPage clickAdmin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
        wait.until(ExpectedConditions.elementToBeClickable(adminMenu)).click();
        wait.until(ExpectedConditions.urlContains("/admin"));
        return new AdminPage(driver);
    }

    @Step("Read sidebar menu items")
    public List<String> getSidebarMenuItems() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
        List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(sidebarItems));
        List<String> names = new ArrayList<>();
        for (WebElement element : elements) {
            names.add(element.getText());
        }
        return names;
    }
}