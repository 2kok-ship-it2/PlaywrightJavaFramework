package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AdminEventsPage {
    Page page;
    private static final String event_title_input = "#event-title-input";
    private static final String describe_event_placeholder = "Describe the event…";
    //private static final String combobox_role = ;
    private static final String city_label = "City*";
    private static final String venue_placeholder = "Venue name & address";
    private static final String date_time = "input[id='event-date-&-time']";
    private static final String price_placeholder = "0.00";
    private static final String total_seats_label = "Total Seats*";

    //constructor
    public AdminEventsPage(Page page){
        this.page = page;
    }

    public void goTo(){
        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
    }


    public void createEvent(String title, String description, String city, String venue, String datetime, String price, String numSeats){
        // create event
        page.locator(event_title_input).fill(title, new Locator.FillOptions().setTimeout(10000));
        //Description
        page.getByPlaceholder(describe_event_placeholder).fill(description);
        // category
        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Category")).selectOption("Workshop");
        //City
        page.getByLabel(city_label).fill(city);
        //Venue
        page.getByPlaceholder(venue_placeholder).fill(venue);
        //Event Date & Time
        // 2026-11-14T10:14
        page.locator(date_time).fill(datetime);
        //Price
        page.getByPlaceholder(price_placeholder).fill(price);
        //Total Seats
        page.getByLabel(total_seats_label).fill(numSeats);


        page.waitForTimeout(3000);

        // click button
        // this will override the global and default page timeouts only for this one click action to 12sec
        page.getByText("+ Add Event", new Page.GetByTextOptions().setExact(true)).click(new Locator.ClickOptions().setTimeout(12000));

        // verify you see the success message
        assertThat(page.getByText("Event created!")).isVisible();

    }
}
