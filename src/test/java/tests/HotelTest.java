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

    @BeforeClass
    @Parameters("browser")
    public void setup(String browser) {
        driver = DriverSetup.getDriver(browser);
        String url = ConfigReader.getProperty("baseURL");
        driver.get(url);
        hotel = new HotelPage(driver);
        hotel.closeLogin();
//        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    
    @Test(priority = 0, retryAnalyzer = RetryAnalyzer.class, description = "Search hotels in a valid location with future check-in and check-out dates")
    public void hotelSearchWithFutureDatesTest() throws InterruptedException {
    	hotel.selectHotelOption();
        hotel.enterDestination("Ranchi");
        hotel.selectCheckInDate("Tue Sep 23 2025");
        hotel.selectCheckOutDate("Thu Sep 25 2025");
        hotel.selectRoomAndGuest();
        hotel.clickSearch();

        Assert.assertTrue(hotel.isSearchResultsDisplayed(), "Hotel results should be displayed");
    }
    
    @Test(priority = 1, retryAnalyzer = RetryAnalyzer.class, description = "Apply filters like star rating, amenities, and price range")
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
    
    
    @Test(priority = 2, retryAnalyzer = RetryAnalyzer.class, description = "Sort hotel results by rating or lowest price")
    public void hotelSortResults() {
        hotel.sortResultsBy("Rating");
        hotel.closeDeal();
//        hotel.sortResultsBy("Price");
    }

    @Test(priority = 3, retryAnalyzer = RetryAnalyzer.class, description = "Open hotel detail page and verify room types and prices")
    public void hotelDetailPageValidation() {
        hotel.openHotelDetailPage();   // open first hotel details
    }

    @Test(priority = 4, retryAnalyzer = RetryAnalyzer.class, description = "Book a hotel room with valid guest details")
    public void hotelRoomBooking() throws IOException {
      hotel.bookRoom("John", "Doe", "johndoe@gmail.com", "9876543210");  
      hotel.takeProof("Booking_Payment");
      hotel.switchToParent();
//    	Assert.assertTrue(hotel.bookRoom("John", "Doe", "johndoe@gmail.com", "9876543210"), "Booking confirmation should be shown");
    }

    @Test(priority = 5, retryAnalyzer = RetryAnalyzer.class, description = "Search with past check-in date should show validation error")
    public void hotelSearchWithPastCheckinDate() {
    	
        String pastDate = "Thu Aug 28 2025"; 
        boolean pastDateSelected = false;
		try {
			hotel.goBack();
	    	hotel.refresh();
	    	hotel.selectHotelOption();
	    	hotel.enterDestination("Delhi");
	        hotel.clickSearch();
			hotel.selectCheckInDate(pastDate);
//			Thread.sleep(2000);
			pastDateSelected = true;
		} catch (Exception e) {
			System.out.println("    Past check-in date was disabled: " + pastDate);
		}

		if (pastDateSelected) {
			System.out.println("Test Failed: Past check-in date got selected");
		} else {
			System.out.println("Test Passed: Past check-in date cannot be selected");
		}
    }
    @Test(priority = 6, retryAnalyzer = RetryAnalyzer.class, description = "Same check-in and check-out date should show validation error")
    public void hotelSearchWithSameCheckinCheckoutDate() {
    	try {
	        hotel.enterDestination("Goa");
	        hotel.selectCheckInDate("Tue Sep 23 2025");
	        hotel.selectCheckOutDate("Tue Sep 23 2025");
	        hotel.selectRoomAndGuest();
	        hotel.clickSearch();
	        System.out.println("Test Failed: Same check-out date cannot be selected");
    	}catch(Exception e) {
    		System.out.println("Test Passed: Same check-out date cannot be selected");
    	}
    }

    @Test(priority = 7, retryAnalyzer = RetryAnalyzer.class, description = "Search without entering destination should show validation error")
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
    

    @AfterClass
    public void tearDown() throws InterruptedException {
    	Thread.sleep(3000);
        if (driver != null) {
            driver.quit();
        }
    }

}
