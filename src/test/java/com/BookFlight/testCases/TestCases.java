package com.BookFlight.testCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.BookFlight.pom.HomePage;

public class TestCases {

    WebDriver driver;

    @BeforeTest
    public void launchBrowser()
    {
        System.setProperty(
        "webdriver.chrome.driver",
        "C:\\Users\\Shivani Gungewad\\Desktop\\QA Projects\\chromedriver-win64\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--remote-allow-origins=*");

        options.addArguments("--disable-notifications");

        options.addArguments("--disable-popup-blocking");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.makemytrip.com/flights/");
    }

    @Test
    public void searchFlightTickets()
            throws InterruptedException
    {
        HomePage homepage =
                new HomePage(driver);

        homepage.closePopUp();

        homepage.clickRoundTripButton();

        homepage.enterSourceCity("Pune");

        homepage.enterDestinationCity("Hyderabad");

        homepage.selectDepartureDate();

        homepage.selectReturnDate();

        homepage.clickSearchButton();
    }

    @AfterTest
    public void closeBrowser()
    {
        driver.quit();
    }
}