package tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class mcpExample {
    private Playwright playwright;
    private Browser browser;
    private Page page;

    @BeforeMethod
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
    }

    @Test
    public void searchPlaywrightJavaDocumentationAndVerifyTitle() {
        page.navigate("https://www.google.com");
        Assert.assertEquals(page.title(), "Google");

        page.locator("textarea[name='q']").fill("Playwright Java documentation");
        page.locator("textarea[name='q']").press("Enter");
        page.waitForLoadState();
        //page.waitForFunction("document.title.endsWith('Google Search')");

        Assert.assertTrue(page.title().endsWith("Google Search"),
                "Unexpected Google results title: " + page.title());
        Assert.assertTrue(page.url().contains("q=Playwright+Java+documentation"),
                "The expected search query was not submitted: " + page.url());

    }

    @Test
    public void openOfficialPlaywrightJavaDocumentationAndVerifyTitle() {
        page.navigate("https://playwright.dev/java/docs/intro");
        page.waitForFunction("document.title === 'Installation | Playwright Java'");

        Assert.assertEquals(page.title(), "Installation | Playwright Java");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
}
