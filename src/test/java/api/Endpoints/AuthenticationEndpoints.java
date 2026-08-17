package api.Endpoints;

import static io.restassured.RestAssured.*;
import api.Payloads.AuthenticationPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class AuthenticationEndpoints 
{

	public static Response userRegisterEndpoint(AuthenticationPojo payload)
	{
		
		Response resp=given().contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
				.when().post(Routes.post_AuthUrl);
		
		return resp;
	}
	
	public static Response userLoginEndpoint(AuthenticationPojo payload)
	{
		
		Response resp=given().contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
				.when().post(Routes.post_LoginUrl);
		
		return resp;
	}
	
	public static Response userAuthEndpoint(String token)
	{
		
		Response resp=given().accept(ContentType.JSON)
				.header("Authorization","Bearer "+token)
				.when().get(Routes.get_AuthUrl);
		
		return resp;
	}
}
