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

public class APITesting {
    @Test
    public void e2eAPITest(){
        // hashmap store key value pairs
        HashMap<Object,Object> loginPayload = new HashMap<>();
        loginPayload.put("email", "kokdaren@gmail.com");
        loginPayload.put("password", "t3x@sisVast");

        // event payload
        HashMap<Object,Object> eventPayload = new HashMap<>();
        eventPayload.put("title", "Hub event creation2");
        eventPayload.put("description", "Hub Conference Event example33");
        eventPayload.put( "category", "Conference");
        eventPayload.put("city", "Warmington");
        eventPayload.put("eventDate", "2026-11-21T13:30:00.000Z");
        eventPayload.put("price", 99);
        eventPayload.put("totalSeats", 200);
        eventPayload.put("venue", "123 barnyard street");

        Playwright playwright = Playwright.create();
        APIRequestContext apiRequestContext = playwright.request().newContext();
        APIResponse loginResponse = apiRequestContext.post(
                "https://api.eventhub.rahulshettyacademy.com/api/auth/login",
                RequestOptions.create().setData(loginPayload));

        Assert.assertTrue(loginResponse.ok());
        System.out.println(loginResponse.text());

        String myToken = JsonPath.read(loginResponse.text(), "$.token");
        System.out.println("token is : " + myToken);

        APIResponse createEventResponse = apiRequestContext.post("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setHeader("Authorization", "Bearer " + myToken)
                                       .setData(eventPayload));

        Assert.assertTrue(createEventResponse.ok(), "Event was successfully created");

        Integer eventId = JsonPath.read(createEventResponse.text(), "$.data.id");

        System.out.println("Event ID is: " + eventId);

        // call the get events API and check that the eventId is present
        APIResponse getAllEvents = apiRequestContext.get("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setHeader("Authorization", "Bearer " + myToken)
                        .setQueryParam("page", 1).setQueryParam("limit", 12));

        Assert.assertTrue(getAllEvents.ok(), "All events were retrieved!");

        // filter the response to look for the eventId
        List<Integer> allEventIds = JsonPath.read(getAllEvents.text(),"$.data[*].id");

        System.out.println("List: "+ allEventIds);
        Assert.assertTrue(allEventIds.contains(eventId));

        // delete event
        APIResponse deleteEventResponse = apiRequestContext.delete("https://api.eventhub.rahulshettyacademy.com/api/events/" + eventId,
                RequestOptions.create().setHeader("Authorization", "Bearer " + myToken));
        Assert.assertTrue(deleteEventResponse.ok(), "Event with eventId: "+ eventId + " was deleted!");
        // get all the eventIds
        // call the get events API and check that the eventId is present
        APIResponse getAllEventsAfterDelete = apiRequestContext.get("https://api.eventhub.rahulshettyacademy.com/api/events",
                RequestOptions.create().setHeader("Authorization", "Bearer " + myToken)
                        .setQueryParam("page", 1).setQueryParam("limit", 12));

        List<Integer> deleteEventList = JsonPath.read(getAllEventsAfterDelete.text(), "$.data[*].id");

        // verify that the eventId is no longer present
        Assert.assertFalse(deleteEventList.contains(eventId), "EventId is no longer present");
        System.out.println("List after delete: "+deleteEventList);

        // can practice more with other API calls on the website

        // create booking
        // list bookings
        // cancel bookings
        // etc...




    }

}
