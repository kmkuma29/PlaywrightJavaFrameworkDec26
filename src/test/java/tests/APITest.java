package tests;

import com.jayway.jsonpath.JsonPath;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;

public class APITest {

    @Test
    public void e2eApiTest()
    {
        HashMap<Object,Object> loginPayload = new HashMap<>();
        loginPayload.put("email", "contactmanish.kumar9@gmail.com");
        loginPayload.put("password", "Events@7091258235");



        Playwright playwright = Playwright.create();
        APIRequestContext aPIRequest = playwright.request().newContext();
        APIResponse loginResponse= aPIRequest.post("https://api.eventhub.rahulshettyacademy.com/api/auth/login" ,
                RequestOptions.create().setData(loginPayload));
         Assert.assertTrue(loginResponse.ok());
         System.out.println(loginResponse.text());
        String token = JsonPath.read(loginResponse.text(),"$.token");
        System.out.println("login success : "+ token);

        // create Event
        String eventTitle = "Playwright API Testing";
        HashMap<Object,Object> createEventPayload = new HashMap<>();

        createEventPayload.put("title",eventTitle);
        createEventPayload.put("description", "API testing Description");
        createEventPayload.put("category","Workshop");
        createEventPayload.put("venue", "Test Venue");
        createEventPayload.put("city", "Pune");
        createEventPayload.put("eventDate", "2026-12-31T13:47:00.000Z");
        createEventPayload.put("price", 10);
        createEventPayload.put("totalSeats", 500);


        APIResponse eventResponse = aPIRequest.post("\n" +
                "https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setHeader("Authorization","Bearer "+token)
                        .setData(createEventPayload));
        Assert.assertTrue(eventResponse.ok(), "create Event Api succeeded");
        int eventId = JsonPath.read(eventResponse.text(),"$.data.id");
        System.out.println("Event created with  event Id  : " +eventId);

        // Get Event : https://api.eventhub.rahulshettyacademy.com/api/events?page=1&limit=12
       APIResponse retrieveEvents = aPIRequest.get("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setQueryParam("page","1").setQueryParam("limit","12")
                        .setHeader("Authorization","Bearer "+token));
        Assert.assertTrue(retrieveEvents.ok(), "Event Retrieval Api succeeded");
         List<Integer> allEvents =JsonPath.read(retrieveEvents.text(),"$.data[*].id");
         System.out.println(allEvents);
        Assert.assertTrue(allEvents.contains(eventId) ,"Created event appeared in event list");

        // delete Event : https://api.eventhub.rahulshettyacademy.com/api/events/100872

        APIResponse deleteResponse = aPIRequest.delete("https://api.eventhub.rahulshettyacademy.com/api/events/"+eventId,
                RequestOptions.create().setHeader("Authorization","Bearer "+token));
        Assert.assertTrue(deleteResponse.ok());

        // verify Deletion is success -> GetEvents  and confirm that event id does not exist anymore

        APIResponse verifyRes = aPIRequest.get("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setQueryParam("page","1").setQueryParam("limit","12")
                        .setHeader("Authorization","Bearer "+token));
        Assert.assertTrue(verifyRes.ok(), "Post delete events list call succeeded");

        List<String> titlesAfterDelete =JsonPath.read(verifyRes.text(),"$.data[*].title");
        System.out.println(allEvents);
        Assert.assertFalse(titlesAfterDelete.contains(eventTitle) ,"Deletion Verified : event no longer exist in list");

        List<String> idAfterDelete =JsonPath.read(verifyRes.text(),"$.data[*].id");
        System.out.println(idAfterDelete);
        Assert.assertFalse(idAfterDelete.contains(eventId) ,"Deletion Verified : event no longer exist in list");



    }
}
