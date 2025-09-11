package base;


import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverSetup {
	private static WebDriver driver;
	public static WebDriver getDriver(String browser) {
        WebDriverManager.firefoxdriver();
		
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
		return driver;
	}
}

//public class DriverSetup {
//    // Use ThreadLocal for parallel execution
//    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
//
//    public static WebDriver getDriver(String browser) {
//        if (driver.get() == null) {
//            switch (browser.toLowerCase()) {
//                case "chrome":
//                    WebDriverManager.chromedriver().setup();
//                    driver.set(new ChromeDriver());
//                    break;
//
//                case "edge":
//                    WebDriverManager.edgedriver().setup();
//                    driver.set(new EdgeDriver());
//                    break;
//
//                case "firefox":
//                    WebDriverManager.firefoxdriver().setup();
//                    driver.set(new FirefoxDriver());
//                    break;
//
//                default:
//                    throw new IllegalArgumentException("Invalid browser: " + browser);
//            }
//
//            driver.get().manage().window().maximize();
//        }
//        return driver.get();
//    }

//    public static void quitDriver() {
//        if (driver.get() != null) {
//            driver.get().quit();
//            driver.remove();
//        }
//    }
//}