//package pages;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.TimeoutException;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import utils.ConfigReader;
//
//import java.time.Duration;
//
//public class FooterPage {
//
//    private final WebDriver driver;
//
//    private final By footer = By.xpath("//p[contains(normalize-space(),'OrangeHRM, Inc')]");
//    private final By orangeHrmLink = By.xpath("//a[normalize-space()='OrangeHRM, Inc']");
//
//    public FooterPage(WebDriver driver) {
//        this.driver = driver;
//    }
//
//    private WebDriverWait getWait() {
//        return new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
//    }
//
//    public void scrollToFooter() {
//        WebElement footerElement = getWait().until(ExpectedConditions.visibilityOfElementLocated(footer));
//        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", footerElement);
//    }
//
//    public String getFooterText() {
//        return getWait().until(ExpectedConditions.visibilityOfElementLocated(footer)).getText();
//    }
//
//    public void clickOrangeHrmLink() {
//        getWait().until(ExpectedConditions.elementToBeClickable(orangeHrmLink)).click();
//    }
//
//    public void switchToNewTab() {
//        String originalTab = driver.getWindowHandle();
//        getWait().until(ExpectedConditions.numberOfWindowsToBe(2));
//        for (String tab : driver.getWindowHandles()) {
//            if (!tab.equals(originalTab)) {
//                driver.switchTo().window(tab);
//                break;
//            }
//        }
//    }
//
//    public boolean isUrlContaining(String part) {
//        try {
//            return getWait().until(ExpectedConditions.urlContains(part));
//        } catch (TimeoutException e) {
//            return false;
//        }
//    }
//}
package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

public class FooterPage {

    private final WebDriver driver;

    private final By footer = By.xpath("//p[contains(normalize-space(),'OrangeHRM, Inc')]");
    private final By orangeHrmLink = By.xpath("//a[normalize-space()='OrangeHRM, Inc']");

    public FooterPage(WebDriver driver) {
        this.driver = driver;
    }

    private WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
    }

    @Step("Scroll to footer")
    public void scrollToFooter() {
        WebElement footerElement = getWait().until(ExpectedConditions.visibilityOfElementLocated(footer));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", footerElement);
    }

    @Step("Read footer text")
    public String getFooterText() {
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(footer)).getText();
    }

    @Step("Click 'OrangeHRM, Inc' link")
    public void clickOrangeHrmLink() {
        getWait().until(ExpectedConditions.elementToBeClickable(orangeHrmLink)).click();
    }

    @Step("Switch to the new tab")
    public void switchToNewTab() {
        String originalTab = driver.getWindowHandle();
        getWait().until(ExpectedConditions.numberOfWindowsToBe(2));
        for (String tab : driver.getWindowHandles()) {
            if (!tab.equals(originalTab)) {
                driver.switchTo().window(tab);
                break;
            }
        }
    }

    @Step("Check URL contains: {part}")
    public boolean isUrlContaining(String part) {
        try {
            return getWait().until(ExpectedConditions.urlContains(part));
        } catch (TimeoutException e) {
            return false;
        }
    }
}