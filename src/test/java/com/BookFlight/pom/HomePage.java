package com.BookFlight.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver)
    {
        this.driver = driver;
    }

    By close =
            By.xpath("//span[@class='commonModal__close']");

    By roundTripButton =
            By.xpath("//li[@data-cy='roundTrip']");

    By sourceCity =
            By.id("fromCity");

    By destinationCity =
            By.id("toCity");

    By searchButton =
            By.xpath("//a[contains(text(),'Search')]");

    // Close Popup

    public void closePopUp()
    {
        try
        {
            Thread.sleep(3000);

            driver.findElement(close).click();

            Thread.sleep(2000);

            System.out.println(
            "Popup Closed");
        }
        catch(Exception e)
        {
            System.out.println(
            "Popup Not Displayed");
        }
    }

    // Click Round Trip

    public void clickRoundTripButton()
    {
        try
        {
            Thread.sleep(2000);

            driver.findElement(roundTripButton)
                  .click();

            Thread.sleep(2000);

            System.out.println(
            "Round Trip Selected");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }

    // Enter Source City

    public void enterSourceCity(String fromCity)
    {
        try
        {
            driver.findElement(sourceCity)
                  .click();

            Thread.sleep(2000);

            driver.findElement(
            By.xpath("//input[@placeholder='From']"))
            .sendKeys(fromCity);

            Thread.sleep(4000);

            driver.findElement(
            By.xpath("(//ul[@role='listbox']//li)[1]"))
            .click();

            Thread.sleep(2000);

            driver.findElement(
            By.xpath("//input[@placeholder='From']"))
            .sendKeys(Keys.TAB);

            Thread.sleep(2000);

            System.out.println(
            "Source City Selected");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }

    // Enter Destination City

    public void enterDestinationCity(String toCity)
    {
        try
        {
            driver.findElement(destinationCity)
                  .click();

            Thread.sleep(3000);

            driver.findElement(
            By.xpath("//input[@placeholder='To']"))
            .sendKeys("Hyderabad");

            Thread.sleep(5000);

            driver.findElement(
            By.xpath("(//ul[@role='listbox']//li)[1]"))
            .click();

            Thread.sleep(3000);

            System.out.println(
            "Destination City Selected");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }

    // Select Departure Date

    public void selectDepartureDate()
    {
        try
        {
            Thread.sleep(3000);

            driver.findElement(
            By.xpath("//label[@for='departure']"))
            .click();

            Thread.sleep(3000);

            // Select 15 May 2026

            driver.findElement(
            By.xpath("//div[@aria-label='Fri May 15 2026']"))
            .click();

            Thread.sleep(3000);

            System.out.println(
            "Departure Date Selected");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }

    // Select Return Date

    public void selectReturnDate()
    {
        try
        {
            Thread.sleep(3000);

            // Click next month

            driver.findElement(
            By.xpath("//span[@aria-label='Next Month']"))
            .click();

            Thread.sleep(3000);

            // Select 13 Jun 2026

            driver.findElement(
            By.xpath("//div[@aria-label='Sat Jun 13 2026']"))
            .click();

            Thread.sleep(3000);

            System.out.println(
            "Return Date Selected");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }

    // Click Search Button

    public void clickSearchButton()
    {
        try
        {
            Thread.sleep(3000);

            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            js.executeScript(
            "arguments[0].scrollIntoView(true);",
            driver.findElement(searchButton));

            Thread.sleep(2000);

            driver.findElement(searchButton)
                  .click();

            System.out.println(
            "Search Button Clicked");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}