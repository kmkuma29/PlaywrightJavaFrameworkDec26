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

    @BeforeMethod
    public void setUp()
    {
        // https://eventhub.rahulshettyacademy.com/login

        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
        // Browser browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
        // Browser browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
        page = browser.newPage();
        page.navigate("https://eventhub.rahulshettyacademy.com/login");
        page.setDefaultTimeout(8000); // action like click ,fill wait
        PlaywrightAssertions.setDefaultAssertionTimeout(7000);

    }

    @Test(description = "sandbox banner is shown whem 6 events are returned")
    public void demoTest() throws InterruptedException {

        page.getByPlaceholder("you@email.com").fill("contactmanish.kumar9@gmail.com");
        page.getByLabel("Password").fill("Events@7091258235");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();
        // Thread.sleep(5000);
        assertThat(page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();

        // create event from from admin page
        page.route("**/api/events**", route -> route.fulfill(new Route.FulfillOptions().setPath(Paths.get("src/test/resources/events_6.json"))));
        page.navigate("https://eventhub.rahulshettyacademy.com/events");
        page.waitForTimeout(7000);
        Locator eventCards = page.getByTestId("event-card");
        assertThat(eventCards.first()).isVisible();// 5 sec
        Assert.assertEquals(eventCards.count(), 6);
        //Assert.assertTrue(page.locator(".mx-1").isVisible());
        assertThat(page.locator(".mx-1").first()).isVisible();
        page.waitForTimeout(7000);

        page.route("**/api/events**", route -> route.fulfill(new Route.FulfillOptions().setPath(Paths.get("src/test/resources/events_4.json"))));
        page.navigate("https://eventhub.rahulshettyacademy.com/events");
        Locator eventCards1 = page.getByTestId("event-card");
        assertThat(eventCards1.first()).isVisible();// 5 sec
        Assert.assertEquals(eventCards1.count(), 4);
        //Assert.assertTrue(page.locator(".mx-1").isVisible());
        assertThat(page.locator(".mx-1").first()).isHidden();
        page.waitForTimeout(7000);

    }
      @Test
              public void routeresumetest()
      {

        // route.resume two login id is required

          page.getByPlaceholder("you@email.com").fill("contactmanish.kumar9@gmail.com");
          page.getByLabel("Password").fill("Events@7091258235");
          page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();
          // Thread.sleep(5000);
          assertThat(page.getByRole(AriaRole.LINK,
                  new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();
        page.getByTestId("nav-bookings").click();

        page.route("**/api/bookings**",route -> route.resume(new Route.ResumeOptions().setUrl("https://api.eventhub.rahulshettyacademy.com/api/bookings/72116")));
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("View Details")).first().click();
        assertThat(page.getByText("Booking not found")).isVisible();




    }

}
