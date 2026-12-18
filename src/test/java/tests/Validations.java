package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Validations {
    Playwright playwright;
    Browser browser;

    Page page;
    BrowserContext context;

    @BeforeMethod(alwaysRun = true)
    public void setup(){
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        //browser = playwright.chromium().launch();

        // chrome browser - incognito, browser, OTP
        // working on different browsers in parallel you need to have a separate context
        // this is like have 2 different users logged into the website
        context = browser.newContext();

        // Start tracing before creating / navigating a page.
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));

        page = context.newPage();
        // be default navigate will wait until the page is fully loaded
        page.navigate("https://rahulshettyacademy.com/loginpagePractise/");

       // BrowserContext contextB = browser.newContext();
       // pageB = contextB.newPage();

    }

    @AfterMethod(alwaysRun = true)
    public void teardown(){

        // Stop tracing and export it into a zip archive.
        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("trace.zip")));
    }

    @Test
    public void ChildWindowHandle() {
        Locator blinkingTexts = page.locator(".blinkingText");

        Page childPageA = context.waitForPage(() -> blinkingTexts.first().click());
        // this needs to be called specifically because we are not using navigate
        childPageA.waitForLoadState();
        String redText = childPageA.locator(".red").textContent();

        //Please email us at mentor@rahulshettyacademy.com with below template to receive response

        // can split separately or chain them together
        //String string2ndPart = redText.split("at ")[1];
        //String emailPart = string2ndPart.split(" ")[1];

        // chained split together
        String emailPart = redText.split("at ")[1].split(" ")[0];
        System.out.println(emailPart);

        page.locator("#username").fill(emailPart);

        // get the input value we entered
        // can only retrieve the dynamic input via inputValue()
        System.out.println("second print: " + page.locator("#username").inputValue());
        page.waitForTimeout(5000);
    }


    @Test(groups = "regression")
    public void UIControls() {
        Locator userRadioBtn = page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("User"));
        userRadioBtn.click();

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Okay")).click();

        Assert.assertTrue(userRadioBtn.isChecked());

        Locator checkBoxTerms = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("I Agree to the terms and conditions"));

        checkBoxTerms.check();

        Assert.assertTrue(checkBoxTerms.isChecked());

        page.getByRole(AriaRole.COMBOBOX).selectOption("Teacher");
        //assertThat(page.getByText("Teacher")).isVisible();

        page.waitForTimeout(3000);





    }
}
