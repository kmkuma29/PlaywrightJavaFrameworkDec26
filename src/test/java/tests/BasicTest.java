package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BasicTest {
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

    @Test(description = "Create Event -Book that event and verify if it is booked")
    public void demoTest() throws InterruptedException {

            System.out.print(page.title());   // title : EventHub — Discover & Book Events
            assertThat(page).hasTitle("EventHub — Discover & Book Events");
          //  page.getByLabel("Email").fill("contactmanish.kumar9@gmail.com");

            //locators

            page.getByPlaceholder("you@email.com").fill("contactmanish.kumar9@gmail.com");
            page.getByLabel("Password").fill("Events@7091258235");
            page.getByRole(AriaRole.BUTTON , new Page.GetByRoleOptions().setName("Sign In")).click();
           // Thread.sleep(5000);
            assertThat(page.getByRole(AriaRole.LINK,
                    new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();

            // create event from from admin page
            page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
            page.locator("#event-title-input").fill("QA Summit Rahul Shetty");
            page.locator("#admin-event-form textarea").fill("Rahul Shetty QA Meetups", new Locator.FillOptions().setTimeout(10000));
            page.getByLabel("Category").selectOption("Concert");
            page.getByLabel("City").fill("Test City");
            page.getByLabel("Venue").fill("Test Venue");


        page.getByLabel("Event Date & Time").fill("2026-12-18T07:25");
        page.getByLabel("Price ($)").fill("100");
        page.getByLabel("Total Seats").fill("50");

        page.locator("#add-event-btn").click(new Locator.ClickOptions().setTimeout(12000));
        page.waitForTimeout(5000);
        // Event created!
       // assertThat(page.getByText("Event created!")).isVisible();

      //  step 2 find newly created event in the events page

        page.locator("#nav-events").click();
        page.waitForTimeout(3000);
         Locator eventCards = page.getByTestId("event-card");
        System.out.println(eventCards.count());
        // visibility of the card we have added
      Locator targetCard = eventCards.filter(new Locator.FilterOptions().setHasText("QA Summit Rahul Shetty"));
        assertThat(targetCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));
       String seatText = targetCard.getByText("seats").innerText();
        int seatNumBeforeBooking = Integer.parseInt(seatText.split(" ")[0]);
        System.out.println(seatText);
        targetCard.getByTestId("book-now-btn").click();
        //booking confimation
        page.getByLabel("Full Name").fill("Test student");
        page.locator("#customer-email").fill("test.student@example.com");
        page.getByPlaceholder("+91 98765 43210").fill("9876543210");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();
        assertThat(page.getByText("Your tickets are reserved.")).isVisible();
        String bookingRef = page.locator(".booking-ref").innerText();

        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("View My Bookings")).click();

        //verify in booking history
        Locator bookingCards = page.locator("#booking-card");
        Locator targetBookingCard = bookingCards.filter(new Locator.FilterOptions().setHasText(bookingRef));
        assertThat(targetBookingCard).isVisible();

      // seat count reduction check
        page.locator("#nav-events").click();
        page.waitForTimeout(1000);
        Locator eventCardsAfterBooking = page.getByTestId("event-card");
//        System.out.println(eventCardsAfterBooking.count());
        // visibility of the card we have added
        Locator targetCardAfterBooking = eventCardsAfterBooking.filter(new Locator.FilterOptions().setHasText("QA Summit Rahul Shetty"));
//        assertThat(targetCardAfterBooking).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));
        String seatTextAfterBooking = targetCardAfterBooking.getByText("seats").innerText();
        System.out.println(seatTextAfterBooking);
        // afterbooking seat< befreboooking seat

        int seatNumAfterBooking = Integer.parseInt(seatTextAfterBooking.split(" ")[0]);

        Assert.assertTrue(seatNumBeforeBooking>seatNumAfterBooking);



        }

    @AfterMethod
    public void tearDown()
    {

    }
}

