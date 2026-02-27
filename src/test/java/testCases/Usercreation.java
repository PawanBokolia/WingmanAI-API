package testCases;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import endPoints.UserEndPoints;
import io.restassured.response.Response;
import payload.Authentication;
import payload.User;

public class Usercreation {
	
	Faker faker;
	User userPayload;
	Authentication auth;
    public  String token;
    public  int id;
	
	@BeforeClass
	public void setup()
	{
		faker = new Faker();
		userPayload=new User();
		
		userPayload.setEmail(faker.internet().emailAddress());
		userPayload.setFull_name(faker.name().fullName());
		userPayload.setPassword(faker.internet().password());
		userPayload.setRole("installer");
		userPayload.setStatus("active");
	
		auth = new Authentication();
		auth.setEmail("superadmin@wingman.com");
		auth.setPassword("admin@123");
	
	}
	

	@Test(priority=1)
	public void getToken()
	{
		Response response = UserEndPoints.getToken(auth);
		response.then().log().all();
		
		token =response.jsonPath().getString("access_token");
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	
	@Test(priority=2)
	public void postUser()
	{
		Response response = UserEndPoints.createUser(userPayload,token);
		response.then().log().all();
		
		id = response.jsonPath().getInt("id");
		Assert.assertEquals(response.getStatusCode(), 201);
	}
	

	@Test(priority=3)
	public void usersList()
	{
		Response response = UserEndPoints.usersList(token);
		response.then().log().all();
		
		//Creating JsonArray for getting the response 
		JSONArray arr = new JSONArray(response.asString());
		JSONObject object = null;
		
		for(int i=0; i<arr.length(); i++)
		{
			JSONObject obj = arr.getJSONObject(i);
			
			if(obj.getInt("id")==9)
			{
				object = obj;
			}
		}
		
		System.out.println(object);
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
	
	
	@Test(priority=4)
	public void deleteUser()
	{
		Response response = UserEndPoints.deleteUser(id,token);
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 204);
	}
	
	
	
	
	
		
}
