package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.DriverSetup;
import pages.FlightPage;
import utils.ConfigReader;

public class FlightTest {
	
	FlightPage flight;
	WebDriver driver;
	
	@BeforeClass(groups = {"regression", "smoke"})
	@Parameters("browser")
    public void openBrowser(String browser) {
        driver = DriverSetup.getDriver(browser);
        String url = ConfigReader.getProperty("baseURL");
        driver.get(url);
        flight = new FlightPage(driver);  
        flight.closeLogin();
    }
	@Test(priority = 1, groups = {"regression", "smoke"})
	public void ads() {
		flight.closeAds();
	}
	
	@Test(priority=2, groups = {"regression", "smoke"})
	public void OneWayTrip() throws InterruptedException {
		flight.selectFromLocation("Kolkata");
		flight.selectToLocation("Delhi");
		flight.selectDepartureDate("Tue Sep 23 2025");
		flight.clickSearch();
		flight.navigateToHome();
		flight.closeAds();
	}
	@Test(priority = 3, groups = {"regression"})
	public void RoundTrip() throws InterruptedException {
		flight.clickCheckBox();
		flight.selectFromLocation("delhi");
		flight.selectToLocation("Kolkata");
		flight.selectDepartureDate("Tue Sep 23 2025");
		flight.selectReturnDate("Thu Sep 25 2025");
		flight.clickSearch();
		flight.navigateToHome();
		flight.closeAds();
	}
	
	@AfterClass(groups = {"regression", "smoke"})
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}