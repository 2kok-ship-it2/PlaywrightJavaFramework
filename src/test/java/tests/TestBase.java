package tests;

import com.microsoft.playwright.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Properties;

public class TestBase {
    Playwright playwright;
    Browser browser;
    BrowserContext context;
    Page page;
    String base_url;

    @BeforeMethod(alwaysRun = true)
    public void setup() throws IOException {
        Properties myprop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
        myprop.load(fis);
        //mvn test -PRegression -Dbroswer=firefox -Denv=dev
        // if the browser is set at maven level, it takes priority
        String browserName = System.getProperty("browser") != null ? System.getProperty("browser") : myprop.getProperty("browser");
        System.out.println("Browser being used is: " + browserName);
        String envName = System.getProperty("env") != null ? System.getProperty("env") : myprop.getProperty("env");
        System.out.println("ENV being used is: " + envName);
        //String browserName = myprop.getProperty("browser");

        playwright = Playwright.create();

        if("firefox".contentEquals(browserName)){
            browser = playwright.firefox().launch();
        }else if ("webkit".contentEquals(browserName))
        {
            browser = playwright.webkit().launch();
        }else {
            // Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
           // browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            browser = playwright.chromium().launch();
        }

        context = browser.newContext();

        // Start tracing before creating / navigating a page.
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));

        page = context.newPage();
        // be default navigate will wait until the page is fully loaded

        //page = browser.newPage();
        base_url = myprop.getProperty(envName+".baseurl");
   }

    @AfterMethod(alwaysRun = true)
    public void teardown(){
        // Stop tracing and export it into a zip archive.
        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("trace2.zip")));
    }
}
