package Pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage {
    Page page;
    String base_url;
    private static final String email_placeholder = "you@email.com";
    private static final String password_label = "Password";

    // constructor
    public LoginPage(Page page, String baseurl){
        this.page = page;
        this.base_url = baseurl;
    }

    public DashboardPage loginToApplication(){

        page.navigate(base_url);
        System.out.println("page title is: " + page.title());
        // by default timeout for assertions is 5sec
        assertThat(page).hasTitle("EventHub — Discover & Book Events");

        page.getByPlaceholder(email_placeholder).fill("kokdaren@gmail.com");
        page.getByLabel(password_label).fill("t3x@sisVast");

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();

        //DashboardPage dashboardPage =

        return new DashboardPage(page);
    }


}
