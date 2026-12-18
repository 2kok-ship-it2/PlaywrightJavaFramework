package Pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.awt.print.Book;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BookingFormPage {

    Page page;
    private static final String FULL_NAME = "#customerName";
    private static final String EMAIL = "#customer-email";
    private static final String TICKET_COUNT = "#ticket-count";
    private static final String PHONE = "#phone";
    //private static final String

    public BookingFormPage(Page page){
        this.page = page;
    }

    public String fillAndConfirm(Page page, String fullName, String email, String phone){

        assertThat(page.locator(TICKET_COUNT)).hasText("1");

        // fill in form details
        page.locator(FULL_NAME ).fill(fullName);
        page.locator(EMAIL ).fill(email);
        page.locator(PHONE).fill(phone);

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();

        // get booking ref number
        String bookingRefNumber = page.locator(".booking-ref").innerText();
        System.out.println("booking ref is : " + bookingRefNumber);

        assertThat(page.getByText("Booking Confirmed!")).isVisible();
        assertThat(page.getByText("Your tickets are reserved.")).isVisible();

        return bookingRefNumber;
    }
}
