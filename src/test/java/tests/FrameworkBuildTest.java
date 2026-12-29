package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import pages.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FrameworkBuildTest extends TestBase {


    @Test( groups = {"framework"}, description = "Create Event -Book that event and verify if it is booked")
    public void demoTest() throws InterruptedException {
        String eventTitle ="Playwright Framework Test";

        LoginPage loginPage = new LoginPage(page,base_Url);
        DashboardPage dashboardPage =loginPage.loginToApplication();

        dashboardPage.waitForEventsToLoad();
           // Thread.sleep(5000);


            // create event from from admin page
        AdminEventsPage adminEventsPage =new AdminEventsPage(page);
        adminEventsPage.goTo();
        adminEventsPage.createEvent(eventTitle,
                "PlayWright test event",
                "Concert",
                "Test City",
                "Test Venue",
                "2027-12-18T07:25",
                "100",
                "50");

        // Event created!
       // assertThat(page.getByText("Event created!")).isVisible();

      //  step 2 find newly created event in the events page

        EventsPage eventsPage = new EventsPage(page);
        eventsPage.goToEvent();
        //eventsPage.waitforEventsToload();
        // visibility of the card we have added
         Locator targetCard = eventsPage.findEventCard(eventTitle);
        int seatNumBeforeBooking = eventsPage.getSeatsCount(targetCard);
        BookingFormPage bookingFormPage= eventsPage.proceedToBookingEvent(targetCard);
        //booking confirmation book ticket for the event
        bookingFormPage.fillAndConfirm("Test Student",
                "test.student@example.com",
                "9876543210");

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

