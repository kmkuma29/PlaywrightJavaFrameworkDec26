package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BookingFormPage {
    Page page;
   // private static final String TICKET_COUNT_ID = "#ticket-count";
    private static final String FULL_NAME_LABLE = "Full Name";
    private static final String CUSTOMER_EMAIL_ID = "#customer-email";
    private static final String PHONE_PLACEHOLDER = "+91 98765 43210";
   // private static final String CONFRIM_BTN = ".confirm-booking-btn";
    public BookingFormPage(Page page)
    {
        this.page=page;
    }


    public void fillAndConfirm( String fullName, String email, String  phone )
    {
        page.getByLabel(FULL_NAME_LABLE).fill(fullName);
        page.locator(CUSTOMER_EMAIL_ID).fill(email);
        page.getByPlaceholder(PHONE_PLACEHOLDER).fill(phone);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();

        assertThat(page.getByText("Your tickets are reserved.")).isVisible();
       // String bookingRef = page.locator(".booking-ref").innerText();

        //page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("View My Bookings")).click();
    }
}
