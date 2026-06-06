package api.endpoints;
import static io.restassured.RestAssured.*;

import java.util.ResourceBundle;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
public class UserEndPoints2 {
	
	//method created for to get URL's from properties file
	static ResourceBundle getURL()
	{
		ResourceBundle routes = ResourceBundle.getBundle("routes");// load properties file
		return routes;
	}
	
//this class is created to perform create,read,update,delete requests
	
	public static Response createUser(User payload)
	{
		String post_url = getURL().getString("post_url");
		Response res =given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(payload)
		
		.when()
		.post(post_url);
		
		return res;
	}
	
	public static Response readUser(String userName)
	{
		String get_url = getURL().getString("get_url");
		Response res = given()
		.pathParam("username", userName)
		
		.when()
		.get(get_url);
		
		return res;
	}
	
	public static Response updateUser(String userName,User payload)
	{
		String put_url = getURL().getString("put_url");
		Response res =given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(payload)
		.pathParam("username", userName)
		
		.when()
		.put(put_url);
		
		return res;
	}
	
	public static Response deleteUser(String userName)
	{
		String delete_url = getURL().getString("delete_url");
		Response res = given()
		.pathParam("username", userName)
		
		.when()
		.delete(delete_url);
		
		return res;
	}

}
