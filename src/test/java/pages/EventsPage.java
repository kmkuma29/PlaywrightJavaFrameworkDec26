package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class EventsPage {
    Page page;

    public EventsPage(Page page)
    {
      this.page =page;
    }
    public void goToEvent()
    {

        page.locator("#nav-events").click();
        page.waitForTimeout(3000);
    }

    public Locator waitforEventsToload()
    {
        Locator eventCards = page.getByTestId("event-card");
        assertThat(eventCards.first()).isVisible();
        System.out.println(eventCards.count());
        return eventCards;
    }
    public Locator findEventCard(String titleCard)
    {
         Locator eventCards= waitforEventsToload();
        Locator targetCard = eventCards.filter(new Locator.FilterOptions().setHasText(titleCard));
       // assertThat(targetCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));
        //"QA Summit Rahul Shetty"
        return targetCard;
    }

    public int getSeatsCount(Locator targetCard)
    {
        // Locator targetCard= findEventCard(titleCard);
       // assertThat(targetCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));
        String seatText = targetCard.getByText("seats").innerText();
        int seatNumBeforeBooking = Integer.parseInt(seatText.split(" ")[0]);
        System.out.println(seatText);

        return seatNumBeforeBooking;
    }

    public BookingFormPage proceedToBookingEvent(Locator targetCard)
    {
       // Locator targetCard= findEventCard(titleCard);
        targetCard.getByTestId("book-now-btn").click();
        return new BookingFormPage(page);
    }


}
