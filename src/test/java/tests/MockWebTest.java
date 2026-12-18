package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class MockWebTest {

    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        page.navigate("https://eventhub.rahulshettyacademy.com/login");

        page.getByPlaceholder("you@email.com").fill("kokdaren@gmail.com");
        page.getByLabel("Password").fill("t3x@sisVast");

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();

        assertThat(page.getByText("Browse Events →", new Page.GetByTextOptions().setExact(true))).isVisible();

        // this will override the default timeouts for actions, default is 10sec
        page.setDefaultTimeout(8000);

        // this is a global override, this will set all assertion timeouts to 7sec
        PlaywrightAssertions.setDefaultAssertionTimeout(7000);
    }


    @Test(description = "show banner when there are 6 events.", groups = "regression")
    public void DemoTest() {


        page.navigate("https://eventhub.rahulshettyacademy.com/events");

        page.route("**/api/events**", route -> route.fulfill(
                new Route.FulfillOptions().setPath(Paths.get("src/test/resources/SixEvents.json"))));

        page.waitForTimeout(5000);

        // assert there are 6 cards
        Locator eventCards = page.getByTestId("event-card");
        Assert.assertEquals(eventCards.count(), 6);

        Locator bannerClass = page.locator(".mx-1");

        assertThat(bannerClass.last()).isVisible();


        // now run it with 4 events and verify the banner is not present
        page.navigate("https://eventhub.rahulshettyacademy.com/events");

        page.route("**/api/events**", route -> route.fulfill(
                new Route.FulfillOptions().setPath(Paths.get("src/test/resources/FourEvents.json"))));


        page.navigate("https://eventhub.rahulshettyacademy.com/events");
        page.waitForTimeout(5000);
        // assert there are 4 cards
        Locator eventCards2 = page.getByTestId("event-card");
        Assert.assertEquals(eventCards2.count(), 4);

        Locator bannerClass2 = page.locator(".mx-1");

        assertThat(bannerClass2.first()).isHidden();
    }

        @Test(description = "mock the request.")
        public void resumeRouteTest() {

        //route.resume (modify request)
        page.getByTestId("nav-bookings").click();
        page.waitForTimeout(15000);
// https://api.eventhub.rahulshettyacademy.com/api/bookings/70911
        page.route("**/api/bookings**", route-> route.resume(new Route.ResumeOptions().setUrl("https://api.eventhub.rahulshettyacademy.com/api/bookings/70781")));
        //click view details of some booking
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("View Details")).first().click();
            page.waitForTimeout(15000);
        assertThat(page.getByText("Access Denied")).isVisible();

    }
}
