package Pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DashboardPage {
    Page page;

    //constructor
    public DashboardPage(Page page){
        this.page = page;
    }

    public void waitForEventsToLoad(){
        assertThat(page.getByText("Browse Events →", new Page.GetByTextOptions().setExact(true))).isVisible();
    }

    public EventsPage browseEvents(){
        page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Browse Events →").setExact(true)).click();

        EventsPage eventsPage = new EventsPage(page);

        return eventsPage;
    }
}
