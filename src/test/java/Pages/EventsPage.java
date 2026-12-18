package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class EventsPage {

    Page page;
    private static String NAV_EVENTS = "#nav-events";

    //constructor
    public EventsPage (Page page){
        this.page = page;
    }

    public void goTo(){
        page.locator(NAV_EVENTS).click();
    }

    public Locator waitForEventsToLoad(){
        Locator eventCards = page.getByTestId("event-card");
        assertThat(eventCards.first()).isVisible();
        return eventCards;
    }

    public Locator findEventCard(String titleCard){
        Locator cardEvents = waitForEventsToLoad();
        Locator targetCard = cardEvents.filter(new Locator.FilterOptions().setHasText(titleCard));
        assertThat(targetCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));
        return targetCard;

    }

    public int getSeatsCount(Locator targetCard){
        String seatAvailableText = targetCard.getByText("seats").innerText();

        int seatIntegerNum = Integer.parseInt(seatAvailableText.split(" ")[0]);
        System.out.println(seatIntegerNum);
        return seatIntegerNum;
    }

    public BookingFormPage proceedToBookingEvent(Locator targetCard){
        targetCard.getByTestId("book-now-btn").click();
        //assertThat(page.getByText(titleCard)).isVisible();
        return new BookingFormPage(page);
    }


}
