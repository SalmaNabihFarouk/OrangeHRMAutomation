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
//public class AddUserPage {
//
//    private final WebDriver driver;
//
//    public AddUserPage(WebDriver driver) {
//        this.driver = driver;
//    }
//
//    public boolean isFieldDisplayed(String labelText) {
//        By label = By.xpath("//label[normalize-space()='" + labelText + "']");
//        try {
//            return new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()))
//                    .until(ExpectedConditions.visibilityOfElementLocated(label)).isDisplayed();
//        } catch (TimeoutException e) {
//            return false;
//        }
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

public class AddUserPage {

    private final WebDriver driver;

    public AddUserPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Check field is displayed: {labelText}")
    public boolean isFieldDisplayed(String labelText) {
        By label = By.xpath("//label[normalize-space()='" + labelText + "']");
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()))
                    .until(ExpectedConditions.visibilityOfElementLocated(label)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}