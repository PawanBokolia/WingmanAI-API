package endPoints;

import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payload.Authentication;
import payload.User;

public class UserEndPoints {

	
	public static Response getToken(Authentication payload)
	{
		Response response = given()
				.contentType(ContentType.JSON)
				.body(payload)
				
				.when()
					.post(Routes.auth_URL);
				
				return response;
	}
	
	public static Response createUser(User payload,String token)
	{
		Response response = given()
			.header("Authorization","Bearer " +token)
			.contentType(ContentType.JSON)
			.body(payload)

		.when()
			.post(Routes.post_URL);
		
		return response;
	}
	
	public static Response deleteUser(int id, String token)
	{
		Response response =given()
				.contentType(ContentType.JSON)
				.header("Authorization","Bearer " +token)
				.pathParam("user_id", id)
				
				.when()
					.delete(Routes.delete_URL);
		
				return response;
	}

	public static Response usersList(String token)
	{
		Response response = given()
			.contentType(ContentType.JSON)
			.header("Authorization","Bearer " +token)
			
		.when()
			.get(Routes.UserList_URL);
		
		return response;
	}
	
	
	
}
