package api.endpoints;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.ResourceBundle;

import org.apache.logging.log4j.core.appender.routing.Route;

import io.restassured.response.Response;

import api.payload.User;

public class UserEndPoints {
	
	//methods created for getting URL's from properties file
	static ResourceBundle getURL()
	{
		ResourceBundle routes= ResourceBundle.getBundle("routes"); //Load properties file // name of thr properties file 
		return routes;
	}
	
	
	public static String getEnv(String env)
	{
		return getURL().getString(env);
	}
	
	public static Response createUser(User payload)
	{
	// read URL from routes. properties files
	String  post_URL= getURL().getString("post_URL");
	
	String token=getURL().getString("token"); //  or read from properties file
	
	String env="dev";
	
	String baseURL=getEnv(env);
	
	Response response= given()
	//.auth().basic("username", "password")	
	// .header("Authorization", "Bearer " + token)		
	.contentType("application/json")  // in video as mentions as .contentType(ContentType.JSON)
	.accept("application/json")   // .accept(ContentType.JSON)	
	.body(payload)
	

	
	
	.when()
	 .post(post_URL);
	 //.post(baseURL);
	  return response;
	}
	
	
	public static Response getUser(String username)
	{
		
		// read URL from routes. properties files
		String  get_URL= getURL().getString("get_URL");
		
		
	Response response=  given()	
	.pathParam("username", username)

	
	.when()
	 .get(get_URL);
	  return response;
	}
	
	
	
	public static Response updateUser(User payload, String username)
	{
		
		// read URL from routes. properties files
		String  put_URL= getURL().getString("put_URL");
		
		
	Response response= given()
	.contentType("application/json")  // in video as mentions as .contentType(ContentType.JSON)
	.accept("application/json")   // .accept(ContentType.JSON)	
	.pathParam("username", username)
	.body(payload)
	
	
	.when()
	 .put(put_URL);
	  return response;
	}
	
	
	public static Response deleteUser(String username)
	{
		
		// read URL from routes. properties files
		String  delete_URL= getURL().getString("delete_URL");
		
		
	Response response= (Response) given()	
	.pathParam("username", username)

	
	.when()
	 .delete(delete_URL);
	  return response;
	}
	
	
	
	
	
	

}
