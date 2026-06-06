package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DDTests {
	
	@Test(priority=1, dataProvider= "Data", dataProviderClass=DataProviders.class)
	public void testPostUser(String userid, String username, String firstname, String lastname, String email,String pwd, String phonenum)
	{
		User userpayload = new User();
		
		userpayload.setId((int)Double.parseDouble(userid));
		userpayload.setUsername(username);
		userpayload.setFirstname(firstname);
		userpayload.setLastname(lastname);
		userpayload.setEmail(email);
		userpayload.setPassword(pwd);
		userpayload.setPhone(phonenum);
		
		Response response = UserEndPoints.createUser(userpayload);
		Assert.assertEquals(response.getStatusCode(),200);
	}
	
	@Test(priority=2, dataProvider= "UserNames", dataProviderClass=DataProviders.class )
	void testDeleteUserByName(String userName)
	{
		Response response = UserEndPoints.deleteUser(userName);
		
		Assert.assertEquals(response.getStatusCode(),200);
	}

}
