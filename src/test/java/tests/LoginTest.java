package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.DriverSetup;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest {
    LoginPage login;
    WebDriver driver;

    @BeforeClass(groups = {"regression", "smoke"})
    @Parameters("browser")
    public void openBrowser(String browser) {
        driver = DriverSetup.getDriver(browser);
        String url = ConfigReader.getProperty("baseURL");
        driver.get(url);
        login = new LoginPage(driver);  
    }
    @Test(priority = 1, groups = {"regression", "smoke"})
    public void EnterLoginCredential() throws InterruptedException {
    	login.enterMobile("9838297040");
    	login.clickContinue();
    }
    
    
    @Test(priority = 2, groups = {"regression", "smoke"})
    public void testClosePopup() {
        login.closeLogin();  
    }

    @AfterClass(groups = {"regression", "smoke"})
    public void destroyBrowser() {
        login.closeBrowser();
    }
}
