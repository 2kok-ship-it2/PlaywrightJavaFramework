package tests;

import Pages.*;
import com.microsoft.playwright.Locator;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.microsoft.playwright.*;
import utils.DataProviderUtil;

import java.io.IOException;
import java.util.HashMap;

public class FrameworkDataDrivenTest extends TestBase{

    @DataProvider(name="eventBookingData")
    public Object[][] eventBookingData() throws IOException {
        return DataProviderUtil.convertJsonDataToHashMap("/src/test/resources/eventData.json");
    }

    @Test(dataProvider = "eventBookingData", description = "Create new event and check it is created.", groups = {"smoke"})
    public void DemoTest(HashMap<String,String> data) {
        LoginPage loginPage = new LoginPage(page, base_url);
        DashboardPage dashboardPage = loginPage.loginToApplication();
        dashboardPage.waitForEventsToLoad();

        AdminEventsPage adminEventsPage = new AdminEventsPage(page);
        adminEventsPage.goTo();
        adminEventsPage.createEvent(
                data.get("title"),
                data.get("description"),
                data.get("city"),
                data.get("venue"),
                data.get("eventDate"),
                data.get("price"),
                data.get("totalSeats"));

        // go to events page and verify the event was added
        EventsPage eventsPage = new EventsPage(page);
        eventsPage.goTo();

        Locator targetCard = eventsPage.findEventCard(data.get("title"));
        int seatIntegerBefore = eventsPage.getSeatsCount(targetCard);
        BookingFormPage bookingFormPage = eventsPage.proceedToBookingEvent(targetCard);
        String bookingNum = bookingFormPage.fillAndConfirm(page, data.get("customerName"), data.get("customerEmail"), data.get("phoneNum"));

        // bookings
        MyBookingsPage myBookingsPage = new MyBookingsPage(page);
        myBookingsPage.goTo(page);
        myBookingsPage.verifyBooking(bookingNum, data.get("title"));

        // go to events page again and verify the seat count has been reduced
        eventsPage.goTo();
        Locator targetCard2 = eventsPage.findEventCard(data.get("title"));
        int seatIntegerAfter = eventsPage.getSeatsCount(targetCard2);

        // compare the integers
        Assert.assertTrue(seatIntegerAfter < seatIntegerBefore);

    }
}
