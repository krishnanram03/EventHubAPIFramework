package api.Endpoints;
import static io.restassured.RestAssured.*;

import api.Payloads.BookingsPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class BookingsEndpoints 
{

	public static Response createBooking(BookingsPojo payload,String token)
	{
		Response res=given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
				.header("Authorization","Bearer "+token)
				.when()
				.post(Routes.bookingsUrl);

		return res;
	}	

	public static Response getEventById(String bookingsId,String token)
	{
		Response res=given()
				.accept(ContentType.JSON)
				.pathParam("id", bookingsId)
				.header("Authorization","Bearer "+token)
				.when()
				.get(Routes.bookingDetailUrl);

		return res;
	}

	public static Response getEventByReference(String refNum,String token)
	{
		Response res=given()
				.accept(ContentType.JSON)
				.pathParam("booking_ref", refNum)
				.header("Authorization","Bearer "+token)
				.when()
				.get(Routes.bookingByRefUrl);

		return res;

	}


	public static Response deleteEventDetails(String bookingsId,String token)
	{

		Response res=given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.pathParam("id", bookingsId)
				.header("Authorization","Bearer "+token)
				.when()
				.delete(Routes.bookingDetailUrl);

		return res;
	}

	public static Response listAllBookings(String token,String ueventId,String ustatus,int pageNo,int recordLimit)
	{
		Response res=given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.queryParam("eventId", ueventId)
				.queryParam("status",ustatus)
				.queryParam("page", pageNo)
				.queryParam("limit", recordLimit)
				.header("Authorization","Bearer "+token)
				.when()
				.get(Routes.bookingsUrl);

		return res;

	}
	
	
	
	
}
