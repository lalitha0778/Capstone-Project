package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.*;
import utils.ScreenshotUtils;

public class FlightBookingTest extends BaseClass {

    @Test
    public void bookFlightTest() {

        HomePage home = new HomePage(driver);
        home.selectCities("Boston", "London");
        ScreenshotUtils.captureScreenshot(driver, "01_CitiesSelected");

        home.clickFindFlights();

        ReservePage reserve = new ReservePage(driver);
        Assert.assertTrue(reserve.verifyFlightsDisplayed());

        ScreenshotUtils.captureScreenshot(driver, "02_FlightsDisplayed");

        reserve.chooseFlight();

        PurchasePage purchase = new PurchasePage(driver);
        purchase.enterDetails();

        ScreenshotUtils.captureScreenshot(driver, "03_DetailsEntered");

        purchase.purchaseFlight();

        ConfirmationPage confirm = new ConfirmationPage(driver);

        Assert.assertTrue(confirm.getConfirmationMessage().contains("Thank you"));

        ScreenshotUtils.captureScreenshot(driver, "04_Confirmation");

        System.out.println("Flight booking completed successfully");
    }
}