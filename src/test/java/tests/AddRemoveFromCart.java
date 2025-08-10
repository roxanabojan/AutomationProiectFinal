package tests;

import helperMethods.ElementHelper;
import helperMethods.PageHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import sharedData.SharedData;

import java.time.Duration;

import static helperMethods.AddRemoveHelper.waitForCartCount;

public class AddRemoveFromCart extends SharedData {

    @Test
    public void testMethod(){

        ElementHelper elementHelper = new ElementHelper(driver);
        PageHelper pageHelper = new PageHelper(driver);

        WebElement catalogElement = driver.findElement(By.xpath("//a[contains(text(),'Catalog')]"));
        elementHelper.clickElement(catalogElement);

        WebElement firstItem = driver.findElement(By.id("product-1"));
        elementHelper.clickElement(firstItem);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement sizeDropdownElement = driver.findElement(By.id("product-select-option-0"));
        Select selectSize = new Select(sizeDropdownElement);
        selectSize.selectByVisibleText("M");

        WebElement addToCartElement1 = driver.findElement(By.id("add"));
        elementHelper.clickElement(addToCartElement1);

        waitForCartCount(driver, 1);

        driver.navigate().back();

        pageHelper.scrollPage(0,600);

        WebElement fourthItem = driver.findElement(By.id("product-5"));
        elementHelper.clickElement(fourthItem);

        WebElement sizeDropdownElement2 = driver.findElement(By.id("product-select-option-0"));
        Select selectSize2 = new Select(sizeDropdownElement2);
        selectSize2.selectByVisibleText("L");

        WebElement addToCartElement2 = driver.findElement(By.id("add"));
        elementHelper.clickElement(addToCartElement2);

        waitForCartCount(driver, 2);

        //aici am pus sa ma redirectioneze la Home pentru ca la back nu apar deloc produsele in cos->cred ca e o prblema la site
        WebElement homeMenuElement = driver.findElement(By.xpath("//a[contains(text(),'Home')]"));
        elementHelper.clickElement(homeMenuElement);

        WebElement myCartElement = driver.findElement(By.cssSelector("a.toggle-drawer.cart.desktop"));
        elementHelper.clickElement(myCartElement);

        WebElement removeFromCartElement = driver.findElement(By.xpath("//a[contains(text(),'Remove')]"));
        elementHelper.clickElement(removeFromCartElement);
    }
}

