package api.Tests;

import java.util.concurrent.TimeUnit;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.github.javafaker.Faker;
import api.Endpoints.EventsEndpoints;
import api.Payloads.EventsPojo;
import api.Utils.TestDataStore;
import io.restassured.response.Response;

public class EventsTest extends Base
{
	EventsPojo epojo=new EventsPojo();
	Faker fk = new Faker();
	String token;
	String eventId;

	@Test(priority=1)
	public void eventCreation()
	{

		epojo.setTitle(fk.book().title());
		epojo.setDescription(fk.lorem().sentence());
		epojo.setCategory("Conference");
		epojo.setVenue(fk.address().cityName());
		epojo.setCity(fk.address().cityName());
		epojo.setEventDate(fk.date().future(30, TimeUnit.DAYS).toInstant().toString());
		epojo.setPrice(500);
		epojo.setTotalSeats(1200);

		token=ensureToken();

		Response res=EventsEndpoints.createNewEvent(epojo, token);
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 201);

		String eventId=res.jsonPath().getString("data.id");
		TestDataStore.set(TestDataStore.EVENT_ID, eventId);
	}


	@Test(priority=2,dependsOnMethods= {"eventCreation"})
	public void eventDetailsCheckout()
	{

		token=requireToken();
		eventId=requireEventId();

		Response res=EventsEndpoints.getEventById(eventId, token);
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);	
	}

	@Test(priority=3,dependsOnMethods= {"eventCreation"})
	public void eventDetailsUpdation()
	{

		epojo.setPrice(600);
		epojo.setTotalSeats(1500);
		token=requireToken();
		eventId=requireEventId();

		Response res=EventsEndpoints.updateEventDetails(epojo, token,eventId);
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);	
	}
	
	@Test(priority=4,dependsOnMethods= {"eventCreation"})
	public void eventDetailsDeletion()
	{

		token=requireToken();
		eventId=requireEventId();

		Response res=EventsEndpoints.deleteEventDetails(eventId, token);
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);	
	}
}
