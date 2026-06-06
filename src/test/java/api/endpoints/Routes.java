package api.endpoints;

public class Routes {
	
//swagger url https://petstore.swagger.io	
	
//create user (POST)    https://petstore.swagger.io/v2/user
//get user (GET)        https://petstore.swagger.io/v2/user/{username}
//update user (PUT)  	https://petstore.swagger.io/v2/user/{username}
//delete user (DELETE)	https://petstore.swagger.io/v2/user/{username}

	
	public static String base_url = "https://petstore.swagger.io/v2";
	
	//user model
	
	public static String post_url = base_url+"/user";
	public static String get_url = base_url+"/user/{username}";
	public static String put_url = base_url+"/user/{username}";
	public static String delete_url = base_url+"/user/{username}";
	
	//store model
	
	//here we can create store model url's
	
	//pet model
	
	//here we can create pet model url's
}
