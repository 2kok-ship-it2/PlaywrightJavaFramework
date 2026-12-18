package tests;

import Pages.*;
import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FrameworkTest extends TestBase{

    @Test(description = "Create new event and check it is created.", groups = {"smoke"})
    public void DemoTest() {

        // these use the general browser engines
        // Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        // Browser browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
        // Browser browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));

        // this will use the msedge browser on your local machine
        //Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("msedge").setHeadless(false));
        String title = "Quality workshopA";
        String description = "Quality workshopA description";
        String city = "California";
        String venue = "LA Conference centre";
        String datetime = "2026-12-30T10:14";
        String price = "99.00";
        String seats = "100";
        String customerName = "Barbie Doll";
        String customerEmail = "barbie@homeworld.net";
        String phoneNum = "905 876 3563";


        LoginPage loginPage = new LoginPage(page, base_url);
        DashboardPage dashboardPage = loginPage.loginToApplication();
        dashboardPage.waitForEventsToLoad();

        AdminEventsPage adminEventsPage = new AdminEventsPage(page);
        adminEventsPage.goTo();
        adminEventsPage.createEvent(title, description, city, venue, datetime, price, seats);



//        System.out.println("page title is: " + page.title());
//        // by default timeout for assertions is 5sec
//        assertThat(page).hasTitle("EventHub — Discover & Book Events");
//
//        page.getByPlaceholder("you@email.com").fill("kokdaren@gmail.com");
//        page.getByLabel("Password").fill("t3x@sisVast");
//
//        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();


        //assertThat(page.getByText("Browse Events →", new Page.GetByTextOptions().setExact(true))).isVisible();

        //page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");


        // this timeout for only this fill will override the global and default values for page timeout to 10sec
//        // create event
//        page.locator("#event-title-input").fill("QAQA KC Conference", new Locator.FillOptions().setTimeout(10000));
//        //Description
//        page.getByPlaceholder("Describe the event…").fill("KOOL Event Description2");
//        // category
//        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Category")).selectOption("Workshop");
//        //City
//        page.getByLabel("City*").fill("Hyperbad");
//        //Venue
//        page.getByPlaceholder("Venue name & address").fill("Toronto Conference Centre, 123 Bay St.");
//        //Event Date & Time
//        // 2026-11-14T10:14
//        page.locator("input[id='event-date-&-time']").fill("2026-11-30T10:14");
//        //Price
//        page.getByPlaceholder("0.00").fill("199.00");
//        //Total Seats
//        page.getByLabel("Total Seats*").fill("500");
//
//        page.waitForTimeout(3000);
//
//        // click button
//        // this will override the global and default page timeouts only for this one click action to 12sec
//        page.getByText("+ Add Event", new Page.GetByTextOptions().setExact(true)).click(new Locator.ClickOptions().setTimeout(12000));
//
//        // verify you see the success message
//        assertThat(page.getByText("Event created!")).isVisible();


        // go to events page and verify the event was added
        EventsPage eventsPage = new EventsPage(page);
        eventsPage.goTo();

        Locator targetCard = eventsPage.findEventCard(title);
        int seatIntegerBefore = eventsPage.getSeatsCount(targetCard);
        BookingFormPage bookingFormPage = eventsPage.proceedToBookingEvent(targetCard);
        String bookingNum = bookingFormPage.fillAndConfirm(page, customerName, customerEmail, phoneNum);

       // assertThat(targetCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));

        //Locator eventCards = page.getByTestId("event-card");
        //Locator targetCard = eventCards.filter(new Locator.FilterOptions().setHasText("QAQA KC Conference2"));

         //this will override the default or global assertion timeout to be 10sec only for this assertion
       // assertThat(targetCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));

         //get the seat count before booking tickets
//        String seatAvailableText = targetCard.getByText("seats").innerText();
//        System.out.println(seatAvailableText);
//
//        int seatIntegerBefore = Integer.parseInt(seatAvailableText.split(" ")[0]);
//        System.out.println(seatIntegerBefore);

        // book tickets
       // targetCard.getByTestId("book-now-btn").click();

       // assertThat(page.getByText("QAQA KC Conference")).isVisible();

        // add another ticket by clicking + button
        // get all buttons
//        Locator buttonsToClick = page.getByRole(AriaRole.BUTTON);
//        System.out.println("number of button on the page: " + buttonsToClick.count());
//
//        assertThat(page.locator("#ticket-count")).hasText("1");

        // fill in form details
//        page.locator("#customerName").fill("Barbie Doll");
//        page.locator("#customer-email").fill("barbie@homeworld.net");
//        page.locator("#phone").fill("519-654-0980");
//
//        // click confirm booking
//        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();

        // get booking ref number
//        String bookingRefNumber = page.locator(".booking-ref").innerText();
//        System.out.println("booking ref is : " + bookingRefNumber);
//
//        assertThat(page.getByText("Booking Confirmed!")).isVisible();
//        assertThat(page.getByText("Your tickets are reserved.")).isVisible();

        //page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("View My Bookings")).click();
        // verify the number of tickets is reduced by 1

//        Locator bookingCards = page.getByTestId("booking-card");
//
//        Locator targetBooking = bookingCards.filter(new Locator.FilterOptions().setHasText(bookingNum));
//
//        assertThat(targetBooking).isVisible();
//        assertThat(targetBooking).hasText("Quality workshopA");

        MyBookingsPage myBookingsPage = new MyBookingsPage(page);
        myBookingsPage.goTo(page);
        myBookingsPage.verifyBooking(bookingNum, title);

        // go to events page again and verify the seat count has been reduced
        eventsPage.goTo();
        Locator targetCard2 = eventsPage.findEventCard(title);
        int seatIntegerAfter = eventsPage.getSeatsCount(targetCard2);

        //split the string, then convert the string to an integer and compare the values
        //int seatIntegerBefore = Integer.parseInt(seatAvailableText2.split(" ")[0]);

        //System.out.println(seatIntegerAfter);

        // compare the integers
        Assert.assertTrue(seatIntegerAfter < seatIntegerBefore);
//        page.locator("#nav-events").click();
//        page.waitForTimeout(2000);


        //get the target card again so that it is refreshed
//        Locator eventCards2 = page.getByTestId("event-card");
//        Locator targetCard2 = eventCards2.filter(new Locator.FilterOptions().setHasText("Quality workshopA"));

        // this will override the default or global assertion timeout to be 10sec only for this assertion
        //assertThat(targetCard2).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));

        // get the seat count after booking tickets
        String seatAvailableText2 = targetCard2.getByText("seats").innerText();
        System.out.println(seatAvailableText2);
        //assertThat(seatAvailableText2.con)




        }
    }

