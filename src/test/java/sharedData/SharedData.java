package sharedData;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class SharedData {
    public WebDriver driver;

    @BeforeMethod
    public void prepareEnv(){
        String browser = "Chrome";
        switch (browser){
            case "Chrome":
                ChromeBrowser chromeBrowser = new ChromeBrowser();
                chromeBrowser.openBrowser();
                driver = chromeBrowser.getDriver();
                break;
            case "Firefox":
                FirefoxBrowser firefoxBrowser = new FirefoxBrowser();
                firefoxBrowser.openBrowser();
                driver = firefoxBrowser.getDriver();
                break;
        }
    }
    public WebDriver getDriver() {
        return driver;
    }

    @AfterMethod
    public void clearEnvironment(ITestResult result) {
//        if(result.getStatus()==ITestResult.FAILURE){
//            LoggerUtility.errorLog(result.getThrowable().getMessage());
//        }
        //driver.quit();

        //LoggerUtility.infoLog("The browser " + browser + "was closed with success");


        //LoggerUtility.finishTest(this.getClass().getSimpleName());
    }
}
