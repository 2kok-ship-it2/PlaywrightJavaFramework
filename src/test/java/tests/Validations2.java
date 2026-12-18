package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class Validations2 {
        Playwright playwright;
        Browser browser;

        Page page;
        BrowserContext context;

        @BeforeMethod
        public void setup() {
            playwright = Playwright.create();
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            page = browser.newPage();
            page.navigate("https://rahulshettyacademy.com/AutomationPractice/");



        }
        @Test
        public void popupValidation(){
            assertThat(page.getByPlaceholder("Hide/Show Example")).isVisible();
            page.locator("#hide-textbox").click();
            assertThat(page.getByPlaceholder("Hide/Show Example")).isHidden();
            page.onDialog(dialog -> dialog.accept());
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Alert")).click();
            page.waitForTimeout(3000);

            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Mouse Hover")).hover();
            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Top")).click();

            FrameLocator embededPage = page.frameLocator("#courses-iframe");

            embededPage.getByRole(AriaRole.LINK, new FrameLocator.GetByRoleOptions().setName("Learning Paths")).click();
            String theContent = embededPage.locator(".inner-box h1").textContent();
            System.out.println(theContent);

        }

        @Test
        public void screenShotTest(){

            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("myScreenshot.png")));
            Locator hideShowEditBox = page.getByPlaceholder("#hide-textbox");

            hideShowEditBox.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("componentScreenshot.png")));
        }
}
