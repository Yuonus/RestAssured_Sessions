package postapis;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;
import java.util.UUID;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import pojo.User;

public class CreateUserWithPojoTest {
	
	@Test
	public void createUserTest_StaticEmail() {
		baseURI = "https://gorest.co.in";
		
		User user = new User("Sabawoon", "sabawoon@stech.com", "male", "active");
        
		int userId = given().log().all()
			.contentType(ContentType.JSON)
			.body(user) 
			.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8").
		when()
			.post("/public/v2/users").
		then().log().all()
			.assertThat()
				.statusCode(201)
				.and()
				// .body("name", equalTo("Sabawoon")) // We can replace this hardcoded value with a dynamic value using the getName() method.
				.body("name", equalTo(user.getName()))
				.extract()
				.path("id"); // id is without double quotes in the postman
		System.out.println("User ID: " + userId);
		
		// Second Step: Fetch the same user using a GET request and validate the response.
		given().log().all()
		.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
			.when().log().all()
				.get("/public/v2/users/" + userId) // We can also put complete URL here
					.then().log().all()
						.assertThat()
							.statusCode(200)
							.and()
							.statusLine("HTTP/1.1 200 OK")
							.and()
							.time(lessThan(2000L))
							.body("id", equalTo(userId))
							.and()
							.body("name", equalTo(user.getName()))
							.and()
							.body("status", equalTo(user.getStatus()));

	}
	
    /*
      Problem with the above automation:
     
      If you run this test for the second time, it will fail. Why?
      Because the email address has already been registered and cannot be used again.
      How can we solve this issue?
      Solution:
      To solve this issue, I will create a generic method that generates a unique email address every time we execute the test.
      We will then pass the dynamically generated email address to the email field.
      I have already taught you how to generate random email addresses using UUID.
      Now, I will show you another way to generate a unique email address using the System.currentTimeMillis() method.
     */
	
	public static String getRandomEmailId() {
		 return "sabawoon" + System.currentTimeMillis() + "@stech.com";
		// We can also use the Java inbuilt UUID class
		// return "sabawoon" + UUID.randomUUID() + "@stech.com";
 	}
	
	@Test
	public void createUserTest_DynamicEmail() {
		baseURI = "https://gorest.co.in";
		
		User user = new User("Sabawoon", getRandomEmailId(), "male", "active");
        
		int userId = given().log().all()
			.contentType(ContentType.JSON)
			.body(user)
			.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8").
		when()
			.post("/public/v2/users").
		then().log().all()
			.assertThat()
				.statusCode(201)
				.and()
				.body("name", equalTo(user.getName()))
				.extract()
				.path("id"); 
		System.out.println("User ID: " + userId);
		
		// Second Step: Fetch the same user using a GET request and validate the response. 
		given().log().all()
		.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
			.when().log().all()
				.get("/public/v2/users/" + userId)
					.then().log().all()
						.assertThat()
							.statusCode(200)
							.and()
							.statusLine("HTTP/1.1 200 OK")
							.and()
							.time(lessThan(2000L))
							.body("id", equalTo(userId))
							.and()
							.body("name", equalTo(user.getName()))
							.and()
							.body("status", equalTo(user.getStatus()))
							.and()
							.body("email", equalTo(user.getEmail()));

	}
	
    /*
      Now that you have seen how getters are used, what is the purpose of the
      setters that we have created in the "User" class?
     
      Setters will be useful when performing PUT and PATCH requests, where we
      need to update certain properties, such as status or other user details.
     
      We will cover the usage of setters in more detail when we discuss
      PUT and PATCH requests.
     */
}
