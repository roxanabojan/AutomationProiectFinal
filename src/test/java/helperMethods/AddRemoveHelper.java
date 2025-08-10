package helperMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddRemoveHelper {

    public WebDriver driver;

    public AddRemoveHelper(WebDriver driver) {
        this.driver = driver;
    }

    public static void waitForCartCount(WebDriver driver, int expectedCount) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String expectedText = "(" + expectedCount + ")";
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.cssSelector("#cart-target-desktop .count"), expectedText));
    }
}
