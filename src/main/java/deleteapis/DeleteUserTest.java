package deleteapis;

import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;
import com.user.api.User;
import static org.hamcrest.Matchers.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DeleteUserTest {
	
	/* Requirements for DELETE Call
		1: To delete a user, we need the resource ID. (Remember, do not rely on an existing user. You should create a fresh user 
		   for this test.) --> Where can we get the resource ID from?
		2: To obtain the resource ID, we will first send a POST request, capture the userId from the response, and store it in a 
		   holding variable. We can then use that ID in a subsequent DELETE call to delete the resource.
		   --> Verify the status code is 204 (No Content).
		3: Verify that the user has been successfully deleted. To do this, we need to send another GET request using the same userId.
		   --> Verify that the status code is 404 (Not Found), confirming that the resource no longer exists.
	
		Implementation:
		We can reuse the same POJO with Lombok annotations from the User.java class.
		We can also reuse the user creation code from the UpdateUserTest.java class.
	*/

	public static String getRandomEmailId() {
		 return "sabawoon" + System.currentTimeMillis() + "@stech.com";
	}
	
	@Test
	public void deleteUserTest() {
		RestAssured.baseURI = "https://gorest.co.in";
		
		// 1. Creating User
		User user = new User("Sabawoon", getRandomEmailId(), "male", "active");
		Response response = given().log().all()
			.contentType(ContentType.JSON)
			.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
			.body(user) // Serialization happens here
		.when().log().all()
			.post("public/v2/users");
		
		// 2. Validating POST response
		response.then().log().all()
		    .assertThat()
		    .statusCode(201)
		    .and()
		    .statusLine("HTTP/1.1 201 Created")
		    .and()
		    .contentType(ContentType.JSON)
		    .and()
		    .body("id", notNullValue())
		    .and()
		    .body("name", equalTo(user.getName()))
		    .and()
		    .body("email", equalTo(user.getEmail()))
		    .and()
		    .body("gender", equalTo(user.getGender()))
		    .and()
		    .body("status", equalTo(user.getStatus()))
		    .and()
		    .time(lessThan(3000L));
		
		// Fetching the id from the response
		int userId = response.jsonPath().get("id");
		System.out.println("User ID: " + userId);
		
		System.out.println("-------------------------------------------------------");
		
		// 2. Deleting User
		// For deleting the user we don't need any body
		given().log().all()
		.contentType(ContentType.JSON)
		.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
	.when().log().all()
		.delete("public/v2/users/" + userId)
		.then()
		.assertThat()
		.statusCode(204)
		.statusLine("HTTP/1.1 204 No Content")
		.body(emptyOrNullString()); // Verifying the body is empty
		// Since the DELETE request returns a 204 No Content status code, the response body is empty. 
		// Therefore, there is no response body content to validate.
		System.out.println("-------------------------------------------------------");
		
		// 3. Getting the user --> GET Call
		given().log().all()
		.contentType(ContentType.JSON)
		.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
	.when().log().all()
		.get("public/v2/users/" + userId)
		.then()
		.assertThat()
		.statusCode(404)
		.and()
		.statusLine("HTTP/1.1 404 Not Found")
		.and()
		.body("message", equalTo("Resource not found"))
		.body(not(emptyOrNullString())) // Verifying the response body is not empty
		.time(lessThan(3000L)); // Verifying the response time
	}
}
