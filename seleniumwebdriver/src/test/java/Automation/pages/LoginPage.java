package Automation.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Automation.utils.WebUtils;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By email = By.id("Email");
    private By password = By.id("Password");
    private By loginBtn = By.xpath("//button[normalize-space()='Login']");
    private By errorMsg = By.xpath("//span[contains(@class,'field-validation-error')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get("https://demos.telerik.com/aspnet-core/eshop/Account/Login");
        wait.until(ExpectedConditions.elementToBeClickable(email));
    }

    public void login(String emailText, String passwordText) {
        WebElement emailField = wait.until(ExpectedConditions.elementToBeClickable(email));
        WebElement passwordField = wait.until(ExpectedConditions.elementToBeClickable(password));

        WebUtils.clearAndType(emailField, emailText);
        WebUtils.clearAndType(passwordField, passwordText);

        driver.findElement(loginBtn).click();
    }

    public boolean hasErrors() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            shortWait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(errorMsg)
            );
            return driver.findElements(errorMsg).size() > 0;
        } catch (TimeoutException e) {
            return false;
        }
    }
    public void printErrors(String testName) {
        List<WebElement> errors = driver.findElements(errorMsg);

        if (errors.isEmpty()) {
            System.out.println(testName + " ✅ SUCCESS (No validation errors)");
        } else {
            for (WebElement err : errors) {
                System.out.println(testName + " ❌ ERROR: " + err.getText());
            }
        }
    }

    public boolean isStillOnLoginPage() {
        try {
            return driver.findElement(loginBtn).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }


    public List<WebElement> getErrors() {
        return driver.findElements(errorMsg);
    }
}
