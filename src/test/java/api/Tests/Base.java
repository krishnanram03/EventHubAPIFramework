package api.Tests;

import java.util.concurrent.TimeUnit;

import org.testng.SkipException;

import com.github.javafaker.Faker;

import api.Endpoints.AuthenticationEndpoints;
import api.Endpoints.EventsEndpoints;
import api.Payloads.AuthenticationPojo;
import api.Payloads.EventsPojo;
import api.Utils.TestDataStore;
import io.restassured.response.Response;

public class Base {
	 protected Faker fk = new Faker();
	 
	    // ---------- ensure() : idempotent / self-healing ----------
	 
	    protected synchronized String ensureToken() {
	        if (!TestDataStore.has(TestDataStore.TOKEN)) {
	            AuthenticationPojo authdata = new AuthenticationPojo();
	            authdata.setEmail(fk.internet().emailAddress());
	            authdata.setPassword(fk.internet().password(8, 12));
	 
	            AuthenticationEndpoints.userRegisterEndpoint(authdata);
	            Response loginRes = AuthenticationEndpoints.userLoginEndpoint(authdata);
	 
	            String token = loginRes.jsonPath().getString("token");
	            TestDataStore.set(TestDataStore.TOKEN, token);
	        }
	        return TestDataStore.get(TestDataStore.TOKEN);
	    }
	 
	    protected synchronized String ensureEventId() {
	        if (!TestDataStore.has(TestDataStore.EVENT_ID)) {
	            String token = ensureToken();
	 
	            EventsPojo epojo = new EventsPojo();
	            epojo.setTitle(fk.book().title());
	            epojo.setDescription(fk.lorem().sentence());
	            epojo.setCategory("Conference");
	            epojo.setVenue(fk.address().cityName());
	            epojo.setEventDate(fk.date().future(30, TimeUnit.DAYS).toInstant().toString());
	            epojo.setPrice(500);
	            epojo.setTotalSeats(1200);
	 
	            Response res = EventsEndpoints.createNewEvent(epojo, token);
	            String eventId = res.jsonPath().getString("id"); // adjust to your API's actual field name
	            TestDataStore.set(TestDataStore.EVENT_ID, eventId);
	        }
	        return TestDataStore.get(TestDataStore.EVENT_ID);
	    }
	 
	    // ---------- requireX() : strict, no auto-create ----------
	 
	    protected String requireToken() {
	        if (!TestDataStore.has(TestDataStore.TOKEN)) {
	            throw new SkipException(
	                "Required 'token' not found in TestDataStore. " +
	                "Run AuthTestCases.userLogin() first, or run the full suite via testng.xml.");
	        }
	        return TestDataStore.get(TestDataStore.TOKEN);
	    }
	 
	    protected String requireEventId() {
	        if (!TestDataStore.has(TestDataStore.EVENT_ID)) {
	            throw new SkipException(
	                "Required 'eventId' not found in TestDataStore. " +
	                "Run EventsTest.eventCreation() first, or run the full suite via testng.xml.");
	        }
	        return TestDataStore.get(TestDataStore.EVENT_ID);
	    }
	 
	    protected String requireBookingId() {
	        if (!TestDataStore.has(TestDataStore.BOOKING_ID)) {
	            throw new SkipException(
	                "Required 'bookingId' not found in TestDataStore. " +
	                "Run BookingsTest.createBooking() first, or run the full suite via testng.xml.");
	        }
	        return TestDataStore.get(TestDataStore.BOOKING_ID);
	    }
}
