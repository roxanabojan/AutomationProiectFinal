package tests;

import helperMethods.ElementHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import sharedData.SharedData;

import java.time.Duration;

public class SignUpTest extends SharedData {


    @Test
    public void testMethod(){

        ElementHelper elementHelper = new ElementHelper(driver);

        WebElement signUpElement = driver.findElement(By.id("customer_register_link"));
        elementHelper.clickElement(signUpElement);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement firstNameElement = driver.findElement(By.xpath("//div[@id='first_name']//input"));
        String firstNameValue = "Roxana";
        firstNameElement.sendKeys(firstNameValue);

        WebElement lastNameElement = driver.findElement(By.xpath("//div[@id='last_name']//input"));
        String lastNameValue = "Bojan";
        lastNameElement.sendKeys(lastNameValue);

        WebElement emailElement = driver.findElement(By.xpath("//div[@id='email']//input"));
        String emailValue = "test6@test.com";
        emailElement.sendKeys(emailValue);

        WebElement passwordElement = driver.findElement(By.xpath("//div[@id='password']//input"));
        String passwordValue = "Test12345.";
        passwordElement.sendKeys(passwordValue);

        WebElement createButton = driver.findElement(By.cssSelector("input[type='submit'][value='Create']"));
        elementHelper.clickElement(createButton);

        String actualFirstName = firstNameElement.getAttribute("value");
        Assert.assertEquals(firstNameValue, actualFirstName, "First name field is not populated correctly.");

        String actualLastName = lastNameElement.getAttribute("value");
        Assert.assertEquals(lastNameValue, actualLastName, "Last Name field is not populated correctly.");

        String actualEmail = emailElement.getAttribute("value");
        Assert.assertEquals(emailValue, actualEmail, "Email field is not populated correctly.");

        String actualPassword = passwordElement.getAttribute("value");
        Assert.assertEquals(passwordValue, actualPassword, "Password field is not populated correctly.");
    }
}
