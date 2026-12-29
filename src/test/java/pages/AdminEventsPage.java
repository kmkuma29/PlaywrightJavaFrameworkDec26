package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AdminEventsPage {
    Page page;
    private static final String EVENT_TITLE_INPUT ="#event-title-input";
    private static final String DESCRIPTION_TEXTAREA = "#admin-event-form textarea";
    private static final String CATEGORY_LABLE= "Category";
    private static final String CITY_LABLE = "City";
    private static final String VENUE_LABLE = "Venue";
    private static final String DATE_TIME_LABLE= "Event Date & Time";
    private static final String PRICE_LABLE= "Price ($)";
    private static final String TOTAL_SEATS_LABLE= "Total Seats";
    private static final String ADD_EVENT_BTN = "#add-event-btn";
    private static final String SUCCESS_TOAST = "EVENT CREATED!";


    public  AdminEventsPage(Page page)
    {
        this.page=page;
    }

    public void goTo()
    {

        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
    }

    public void createEvent(String title,String description  ,String category, String city , String venue , String dateTime , String price, String totalseats)
    {
        page.locator(EVENT_TITLE_INPUT).fill(title);
        page.locator(DESCRIPTION_TEXTAREA).fill(description, new Locator.FillOptions().setTimeout(10000));
        page.getByLabel(CATEGORY_LABLE).selectOption(category);
        page.getByLabel(CITY_LABLE).fill(city);
        page.getByLabel(VENUE_LABLE).fill(venue);


        page.getByLabel(DATE_TIME_LABLE).fill(dateTime);
        page.getByLabel(PRICE_LABLE).fill(price);
        page.getByLabel(TOTAL_SEATS_LABLE).fill(totalseats);

        page.locator(ADD_EVENT_BTN).click(new Locator.ClickOptions().setTimeout(12000));
        page.waitForTimeout(5000);

        // Event created!
        // assertThat(page.getByText(SUCCESS_TOAST)).isVisible();

    }
}
