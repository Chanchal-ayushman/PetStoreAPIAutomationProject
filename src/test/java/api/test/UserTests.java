package api.test;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import com.github.javafaker.Faker;


import api.endpoints.UserEndPoints;
import api.payload.User;
import io.restassured.response.Response;


/*
 * Step 1: Create Maven Projects
 * Step 2: Update pom.xml with required dependencies
 * Step 3: Create Folder Structure
 * Step 4: Create Routes.java------------> contain URLs
 * Step 5: Create UserEndPoints.java -----------> CURD methods implementation
 * Step 6: Create test cases
 * Step 7: Create data driven test
 *          excel sheet data
 *          ExcelUtility
 *          DataProviders
 *          
 * Step 8: Generate extends reports
 *         Extent reportutility
 *         testng.xml---> add listener class 
 */ 
	 


public class UserTests {
	Faker faker;
	User userpayload;
	
	@BeforeClass()
	public void setupData()
	{
		faker= new Faker();
		
	userpayload=new User();
		
		userpayload.setId(faker.idNumber().hashCode());  // hashcode is used to generate dynamic number
		userpayload.setUsername(faker.name().username());
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().emailAddress());
		userpayload.setPassword(faker.internet().password(5,10));
		userpayload.setPhone(faker.phoneNumber().cellPhone());
		
	
		
	}
	
	@Test (priority=1)
	public void testPostUser()
	{
	Response response= UserEndPoints.createUser(userpayload);
	response.then().log().all(); 
    Assert.assertEquals(response.getStatusCode(),200);
    
	}
	
	
	@Test(priority=2)
	public void testGetUserByname()
	{
		Response response= UserEndPoints.getUser(this.userpayload.getUsername());
		response.then().log().all();
		
		Assert.assertEquals(response.statusCode(), 200);
		//Assert.assertEquals(response.headers().getValue("Content-Type"), "application/json");
		//Assert.assertEquals(response.jsonPath().getString("user"), "chanchal");
		//String name=response.jsonPath().getString("user");
		
	}
	
	@Test(priority=3, description="update method")
	public void testUpdateUser()
	{
		
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().emailAddress());
		
	Response response=UserEndPoints.updateUser(userpayload, this.userpayload.getUsername());	
	 response.then().log().all();
	 Assert.assertEquals(response.statusCode(),200);
	 
	 
	 //checking data after update
	 
	 Response responseAfterUpdate= UserEndPoints.getUser(this.userpayload.getUsername());
	 responseAfterUpdate.then().log().all();
	 Assert.assertEquals(responseAfterUpdate.statusCode(), 200);
		
	 
	 //Assert.assertEquals(response.body().jsonPath().equals("message"), "suceesful message");
}
	
	
	@Test(priority=4)
	public void testDeleteUser()
	{
		Response response= UserEndPoints.deleteUser(this.userpayload.getUsername());
		response.then().log().all();
		
		Assert.assertEquals(response.statusCode(), 404);
		
	}
	
	
	
}
