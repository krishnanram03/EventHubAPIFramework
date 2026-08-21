package api.Endpoints;
import static io.restassured.RestAssured.*;

import api.Payloads.EventsPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class EventsEndpoints 
{

	public static Response createNewEvent(EventsPojo payload,String token)
	{
		Response res=given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
				.header("Authorization","Bearer "+token)
				.when()
				.post(Routes.eventsUrl);

		return res;
	}	

	public static Response getEventById(String eventid,String token)
	{
		Response res=given()
				.accept(ContentType.JSON)
				.pathParam("id", eventid)
				.header("Authorization","Bearer "+token)
				.when()
				.get(Routes.eventsDetailUrl);

		return res;
	}

	public static Response updateEventDetails(EventsPojo payload,String token,String eventId)
	{
		Response res=given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
				.pathParam("id",eventId)
				.header("Authorization","Bearer "+token)
				.when()
				.put(Routes.eventsDetailUrl);

		return res;

	}


	public static Response deleteEventDetails(String eventid,String token)
	{

		Response res=given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.pathParam("id", eventid)
				.header("Authorization","Bearer "+token)
				.when()
				.delete(Routes.eventsDetailUrl);

		return res;
	}

	public static Response listOfAllEvents(String token,String ucategory,String ucity,String usearch,int pageNo,int recordLimit)
	{
		Response res=given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.queryParam("category", ucategory)
				.queryParam("city",ucity)
				.queryParam("search", usearch)
				.queryParam("page", pageNo)
				.queryParam("limit", recordLimit)
				.header("Authorization","Bearer "+token)
				.when()
				.get(Routes.eventsUrl);

		return res;

	}

}
