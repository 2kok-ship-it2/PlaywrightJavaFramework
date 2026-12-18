package tests;

import Pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CancelBookingTest extends TestBase {

    @Test(description = "Cancel the first booking and verify it is removed.")
    public void cancelFirstBookingAndVerifyItIsRemoved() {
        LoginPage loginPage = new LoginPage(page, base_url);
        DashboardPage dashboardPage = loginPage.loginToApplication();
        dashboardPage.waitForEventsToLoad();

        EventsPage eventsPage = dashboardPage.browseEvents();
        eventsPage.waitForEventsToLoad();

        Assert.assertTrue(page.url().endsWith("/events"), "Events page did not load");

        MyBookingsPage myBookingsPage = new MyBookingsPage(page);
        myBookingsPage.clickMyBookingsTab();
        Assert.assertTrue(page.url().endsWith("/bookings"), "My Bookings page did not load");

        BookingDetailsPage bookingDetailsPage = myBookingsPage.openFirstBookingDetails();
        bookingDetailsPage.waitForBookingDetailsToLoad();

        Assert.assertTrue(page.url().matches(".*/bookings/\\d+"),
                    "Booking details page did not load: " + page.url());

        String bookingPath = bookingDetailsPage.verifyLoadedAndGetPath();
        myBookingsPage = bookingDetailsPage.cancelBooking();
        Assert.assertTrue(page.url().endsWith("/bookings"),
                "Cancellation did not return to My Bookings");
        myBookingsPage.verifyBookingRemoved(bookingPath);
    }
}
