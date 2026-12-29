package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.*;
import utils.DataProviderUtil;

import java.io.IOException;
import java.util.HashMap;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FrameworkBuildDataDrivenTest extends TestBase {

    @DataProvider(name="eventBookingData")
    public Object[][] eventBookingData() throws IOException {
        return  DataProviderUtil.getJsonDataToMap("src/test/resources/eventBookingData.json");

    }


    @Test(groups = {"framework"} , dataProvider = "eventBookingData", description = "Create Event -Book that event and verify if it is booked")
    public void demoTest(HashMap<String,String> data) throws InterruptedException {
        //String eventTitle ="Playwright Framework Test";

        LoginPage loginPage = new LoginPage(page,base_Url);
        DashboardPage dashboardPage =loginPage.loginToApplication();

        dashboardPage.waitForEventsToLoad();
           // Thread.sleep(5000);


            // create event from from admin page
        AdminEventsPage adminEventsPage =new AdminEventsPage(page);
        adminEventsPage.goTo();
        adminEventsPage.createEvent(data.get("titlePrefix"),
                data.get("description"),
                data.get("category"),
                data.get("city"),
                data.get("venue"),
                data.get("dateTime"),
                data.get("price"),
                data.get("totalSeats"));

        // Event created!
       // assertThat(page.getByText("Event created!")).isVisible();

      //  step 2 find newly created event in the events page

        EventsPage eventsPage = new EventsPage(page);
        eventsPage.goToEvent();
        //eventsPage.waitforEventsToload();
        // visibility of the card we have added
         Locator targetCard = eventsPage.findEventCard(data.get("titlePrefix"));
        int seatNumBeforeBooking = eventsPage.getSeatsCount(targetCard);
        BookingFormPage bookingFormPage= eventsPage.proceedToBookingEvent(targetCard);
        //booking confirmation book ticket for the event
        bookingFormPage.fillAndConfirm(data.get("fullName"),
                data.get("email"),
                data.get("phone"));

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
        System.out.println(eventCardsAfterBooking.count());
        // visibility of the card we have added
//        Locator targetCardAfterBooking = eventCardsAfterBooking.filter(new Locator.FilterOptions().setHasText("QA Summit Rahul Shetty"));
////        assertThat(targetCardAfterBooking).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));
//        String seatTextAfterBooking = targetCardAfterBooking.getByText("seats").innerText();
//        System.out.println(seatTextAfterBooking);
//        // afterbooking seat< befreboooking seat
//
//        int seatNumAfterBooking = Integer.parseInt(seatTextAfterBooking.split(" ")[0]);
//
//       // Assert.assertTrue(seatNumBeforeBooking>seatNumAfterBooking);



        }

    @AfterMethod
    public void tearDown()
    {

    }
}

