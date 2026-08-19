package api.Tests;

import java.util.concurrent.TimeUnit;

import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.Endpoints.EventsEndpoints;
import api.Payloads.EventsPojo;
import io.restassured.response.Response;

public class EventsTest extends AuthTestCases
{
EventsPojo epojo=new EventsPojo();
Faker fk = new Faker();
String token;

	@Test(priority=1)
	public void eventCreation(ITestContext con)
	{
		epojo.setTitle(fk.book().title());
		epojo.setDescription(fk.lorem().sentence());
		epojo.setCategory("Conference");
		epojo.setVenue(fk.address().cityName());
		epojo.setEventDate(fk.date().future(30, TimeUnit.DAYS).toInstant().toString());
		epojo.setPrice(500);
		epojo.setTotalSeats(1200);
		
		token=con.getSuite().getAttribute("token").toString();
		
	Response res=EventsEndpoints.createNewEvent(epojo, token);
	res.then().log().all();
	Assert.assertEquals(res.getStatusCode(), 201);
		
	}
}
