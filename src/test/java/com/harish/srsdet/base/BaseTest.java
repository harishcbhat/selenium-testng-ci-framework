package com.harish.srsdet.base;

import org.openqa.selenium.WebDriver;                 // browser interface
import org.openqa.selenium.chrome.ChromeDriver;       // Chrome implementation
import org.openqa.selenium.chrome.ChromeOptions;      // Chrome settings
import org.testng.annotations.AfterMethod;            // runs after each test
import org.testng.annotations.BeforeMethod;           // runs before each test
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;                        // shared by all tests

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        // GitHub Actions sets CI=true; locally you can pass -Dheadless=true
        boolean headless = System.getenv("CI") != null || Boolean.getBoolean("headless");
        if (headless) {
            options.addArguments("--headless=new");          // no browser window
            options.addArguments("--no-sandbox");            // needed in Linux containers
            options.addArguments("--disable-dev-shm-usage"); // avoid low shared-memory crashes
        }
        options.addArguments("--window-size=1920,1080");     // same layout everywhere
        driver = new ChromeDriver(options);                  // Selenium Manager finds the driver
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();                   // always close the browser
    }
}
