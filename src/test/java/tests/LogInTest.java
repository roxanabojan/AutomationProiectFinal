package tests;

import helperMethods.ElementHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import sharedData.SharedData;

import java.time.Duration;

public class LogInTest extends SharedData {

    @Test
    public void testMethod(){

        ElementHelper elementHelper = new ElementHelper(driver);

        WebElement logInElement = driver.findElement(By.id("customer_login_link"));
        elementHelper.clickElement(logInElement);

        WebElement emailAddressEelement = driver.findElement(By.id("customer_email"));
        String emailAddressValue = "test3@test.com";
        emailAddressEelement.sendKeys(emailAddressValue);

        WebElement passwordElement = driver.findElement(By.id("customer_password"));
        String passwordValue = "Test12345.";
        passwordElement.sendKeys(passwordValue);

        WebElement signInButton = driver.findElement(By.cssSelector("input.button[value='Sign In']"));
        elementHelper.clickElement(signInButton);

//        String actualEmail = emailAddressEelement.getAttribute("value");
//        Assert.assertEquals(emailAddressValue, actualEmail, "Email field is not populated correctly.");
//
//        String actualPassword = passwordElement.getAttribute("value");
//        Assert.assertEquals(passwordValue, actualPassword, "Password field is not populated correctly");
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        WebElement logoutElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer_logout_link")));
//        Assert.assertTrue(logoutElement.isDisplayed(), "Log out may have failed because Log Out button is not visible.");
    }
}
