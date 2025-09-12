package tests;

import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.*;

import base.DriverSetup;
import listeners.RetryAnalyzer;
import pages.HotelPage;
import utils.ConfigReader;

import java.io.IOException;

public class HotelTest {
    private WebDriver driver;
    private HotelPage hotel;

    @BeforeClass(groups = {"regression", "smoke"})
    @Parameters("browser")
    public void setup(String browser) {
        driver = DriverSetup.getDriver(browser);
        String url = ConfigReader.getProperty("baseURL");
        driver.get(url);
        hotel = new HotelPage(driver);
        hotel.closeLogin();
//        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    
    @Test(priority = 0, groups = {"regression", "smoke"}, retryAnalyzer = RetryAnalyzer.class, description = "Search hotels in a valid location with future check-in and check-out dates")
    public void hotelSearchWithFutureDatesTest() throws InterruptedException {
    	hotel.selectHotelOption();
        hotel.enterDestination("Ranchi");
        hotel.selectCheckInDate("Tue Sep 23 2025");
        hotel.selectCheckOutDate("Thu Sep 25 2025");
        hotel.selectRoomAndGuest();
        hotel.clickSearch();

        Assert.assertTrue(hotel.isSearchResultsDisplayed(), "Hotel results should be displayed");
    }
    
    @Test(priority = 1, dependsOnMethods = {"hotelSearchWithFutureDatesTest"}, groups = {"regression"}, description = "Apply filters like star rating, amenities, and price range")
    public void hotelFilterApplicationTest() throws IOException {
    	hotel.closeDeal();
//        Assert.assertTrue(hotel.applyStarRatingFilter(3));
        Assert.assertTrue(hotel.applyStarRatingFilter(4));
//        Assert.assertTrue(hotel.applyStarRatingFilter(5));
        hotel.closeDeal();
        hotel.applyAmenitiesFilter("Wi-Fi");
        hotel.closeDeal();
        hotel.applyPriceRangeFilter(2000, 5000);
        hotel.closeDeal();
        hotel.takeProof("Amenities");
    }
    
    
    @Test(priority = 2, dependsOnMethods = {"hotelSearchWithFutureDatesTest"}, groups = {"regression"}, description = "Sort hotel results by rating or lowest price")
    public void hotelSortResults() {
        hotel.sortResultsBy("Rating");
        hotel.closeDeal();
//        hotel.sortResultsBy("Price");
    }

    @Test(priority = 3, dependsOnMethods = {"hotelSearchWithFutureDatesTest"}, groups = {"regression"}, description = "Open hotel detail page and verify room types and prices")
    public void hotelDetailPageValidation() {
        hotel.openHotelDetailPage();   // open first hotel details
    }

    @Test(priority = 4, dependsOnMethods = {"hotelDetailPageValidation"}, groups = {"regression"}, description = "Book a hotel room with valid guest details")
    public void hotelRoomBooking() throws IOException {
      hotel.bookRoom("John", "Doe", "johndoe@gmail.com", "9876543210");  
      hotel.takeProof("Booking_Payment");
      hotel.switchToParent();
    }

    @Test(priority = 5, groups = {"regression"}, expectedExceptions = Exception.class, description = "Search with past check-in date should show validation error")
    public void hotelSearchWithPastCheckinDate() {
    	
        String pastDate = "Thu Aug 28 2025";
		hotel.goBack();
	    hotel.refresh();
	    hotel.selectHotelOption();
	    hotel.enterDestination("Delhi");
	    hotel.clickSearch();
		hotel.selectCheckInDate(pastDate);
    }
    @Test(priority = 6, groups = {"regression"}, expectedExceptions = Exception.class, description = "Same check-in and check-out date should show validation error")
    public void hotelSearchWithSameCheckinCheckoutDate() {
	    hotel.enterDestination("Goa");
	    hotel.selectCheckInDate("Tue Sep 23 2025");
	    hotel.selectCheckOutDate("Tue Sep 23 2025");
	    hotel.selectRoomAndGuest();
	    hotel.clickSearch();
    }

    @Test(priority = 7, groups = {"regression"}, description = "Search without entering destination should show validation error")
    public void hotelSearchWithoutDestination() throws IOException {
    	try {
    		hotel.goBack();
        	hotel.refresh();
        	hotel.selectHotelOption();
            hotel.emptyDestination();
            hotel.selectCheckInDate("Tue Sep 23 2025");
            hotel.selectCheckOutDate("Thu Sep 25 2025");
            hotel.clickSearch();
            hotel.takeProof("Empty Destination");
            System.out.println("Test Failed: Search without entering destination should show validation error");
    	}
    	catch(Exception e) {
    		System.out.println("Test Passed: Search without entering destination should show validation error");
    	}

    }
    

    @AfterClass(groups = {"regression", "smoke"})
    public void tearDown() throws InterruptedException {
    	hotel.closeBrowser();
    }

}
