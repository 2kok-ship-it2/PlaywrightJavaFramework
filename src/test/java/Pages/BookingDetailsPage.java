package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BookingDetailsPage {
    private final Page page;

    public BookingDetailsPage(Page page){
        this.page = page;
    }

    public void waitForBookingDetailsToLoad(){
        Locator eventDetailsText = page.getByText("Event Details");
        eventDetailsText.waitFor();
        assertThat(eventDetailsText).isVisible();
    }

    public String verifyLoadedAndGetPath(){
        assertThat(page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setLevel(1))).isVisible();
        String bookingPath = page.url().substring(page.url().indexOf("/bookings/"));
        if (!bookingPath.matches("/bookings/\\d+")) {
            throw new AssertionError("Unexpected booking details URL: " + page.url());
        }
        return bookingPath;
    }

    public MyBookingsPage cancelBooking(){
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Cancel Booking").setExact(true)).click();
        assertThat(page.getByRole(AriaRole.DIALOG)).isVisible();
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Yes, cancel it").setExact(true)).click();
        assertThat(page.getByText("Booking cancelled successfully",
                new Page.GetByTextOptions().setExact(true))).isVisible();
        return new MyBookingsPage(page);
    }
}
