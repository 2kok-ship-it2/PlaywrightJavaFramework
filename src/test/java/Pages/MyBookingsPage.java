package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class MyBookingsPage {
    Page page;
    String bookingsUrl ="https://eventhub.rahulshettyacademy.com/bookings";
    private static String BOOKING_CARD = "booking-card";

    public MyBookingsPage(Page page){
        this.page = page;
    }

    // this assumes user is on the
    public void goTo(Page page){
        page.navigate(bookingsUrl);
        //page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("View My Bookings")).click();
    }

    public void waitForBookingsToLoad(){
        Locator bookingCards = page.getByTestId(BOOKING_CARD);
        assertThat(bookingCards.first()).isVisible();
    }

    public void verifyBooking(String bookingNum, String title){

        Locator bookingCards = page.getByTestId(BOOKING_CARD);
        Locator targetBooking = bookingCards.filter(new Locator.FilterOptions().setHasText(bookingNum));

        assertThat(targetBooking).isVisible();
        assertThat(targetBooking).containsText(title);
    }

    public void clickMyBookingsTab(){
        page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("My Bookings").setExact(true)).first().click();
        waitForBookingsToLoad();
    }

    public BookingDetailsPage openFirstBookingDetails(){
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("View Details")).first().click();
        return new BookingDetailsPage(page);
    }

    public void verifyBookingRemoved(String bookingPath){
        assertThat(page.locator("a[href='" + bookingPath + "']")).hasCount(0);
    }
}
