package api.Tests;

import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.github.javafaker.Faker;
import api.Endpoints.AuthenticationEndpoints;
import api.Payloads.AuthenticationPojo;
import io.restassured.response.Response;

public class AuthTestCases 
{

	Faker fk;
	String email;
	String password;
	String token;
	Response res;
	AuthenticationPojo authdata;
	
	@BeforeClass()
	public void beforeTest(ITestContext tok)
	{
		fk=new Faker();
		email=fk.internet().emailAddress();
		password=fk.internet().password(8, 12);
		authdata=new AuthenticationPojo();
		authdata.setEmail(email);
		authdata.setPassword(password);;
		res=AuthenticationEndpoints.userRegisterEndpoint(authdata);
		tok.getSuite().setAttribute("token", token);
	}
	
	@Test(priority=1,groups="Login")
	public void userLogin()
	{
	res=AuthenticationEndpoints.userLoginEndpoint(authdata);
	res.then().log().all();
	token=res.jsonPath().getString("token");
    Assert.assertEquals(res.getStatusCode(), 200);
    Assert.assertTrue(res.jsonPath().get("success"));
	}
	
	@Test(priority=2,dependsOnMethods= {"userLogin"})
	public void userAutentication()
	{
	res=AuthenticationEndpoints.userAuthEndpoint(token);
	res.then().log().all();
    Assert.assertEquals(res.getStatusCode(), 200);
    Assert.assertTrue(res.jsonPath().get("success"));
	}
	
	
}
