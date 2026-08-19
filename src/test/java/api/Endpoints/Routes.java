package api.Endpoints;

public class Routes 
{


	public static final String BASE_URL="https://api.eventhub.rahulshettyacademy.com/api/";


	//Authentication Module
	public static String post_AuthUrl=BASE_URL + "auth/register" ;
	public static String post_LoginUrl=BASE_URL + "auth/login";
	public static String get_AuthUrl=BASE_URL + "auth/me";

	//Events Module
	public static String eventsUrl=BASE_URL + "events" ;
	public static String eventsDetailUrl=BASE_URL + "events/{id}";

	//Bookings Module
	public static String bookingsUrl=BASE_URL + "bookings" ;
	public static String bookingByRefUrl=BASE_URL + "bookings/ref/{booking_ref}" ;
	public static String bookingDetailUrl=BASE_URL + "bookings/{id}";
	
	//Email and Password Details
	public static String email;
	public static String password;

}
