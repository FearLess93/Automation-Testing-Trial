package Automation.utils;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class WebUtils {

    public static void clearAndType(WebElement element, String text) {
        element.sendKeys(Keys.CONTROL + "a");
        element.sendKeys(Keys.DELETE);
        element.sendKeys(text);
    }
}
