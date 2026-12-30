package com.harish.srsdet.tests;

import com.harish.srsdet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class SmokeTest extends BaseTest {

    private static final String BASE_URL = "https://google.com";      // site under test

    @Test
    public void googleHomeTitleContainsGoogle() {
        driver.get(BASE_URL);                                       // open the home page
        String title = driver.getTitle();                           // read the tab title
        Assert.assertTrue(title.contains("Gooogle"),                   // exact, case-sensitive match
                "Unexpected title: " + title);                      // Step 7: change "Ring" to break it
    }

    @Test
    public void googleHomeLoadsOnGoogleDomain() {
        driver.get(BASE_URL);                                       // open the home page
        new WebDriverWait(driver, Duration.ofSeconds(15))           // wait up to 15s
                .until(ExpectedConditions.presenceOfElementLocated(By.tagName("body"))); // page rendered
        Assert.assertTrue(driver.getCurrentUrl().contains("google.com"), // no redirect off-site
                "Unexpected URL: " + driver.getCurrentUrl());
    }

    @Test
    public void testGoogleTextInputField() {
        driver.get(BASE_URL);
        WebElement element = driver.findElement(By.cssSelector("[aria-label=Google]"));
        Assert.assertTrue(element.isDisplayed(), "Element not present");
    }
}
