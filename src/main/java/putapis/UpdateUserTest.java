package putapis;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.user.api.User;
import static org.hamcrest.Matchers.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UpdateUserTest {
	
	public static String getRandomEmailId() {
		 return "sabawoon" + System.currentTimeMillis() + "@stech.com";
	}

	@Test
	public void updateUserTest() {
		
		/*		Requirements for the PUT Call:
	
	        1: We need the resource ID to perform the PUT call. Where can we get the resource ID from?
	        2: We will fetch the resource ID from the POST call.
	        3: The overall flow will be:
	               Create User  --- POST Call --- Fetch the User ID
	               Update User  --- PUT Call  --- Use the Resource ID / User ID
	
	        First Step (User Creation):
	        1: We will use the GoRest API: https://gorest.co.in.
	        2: We have already created a POJO using Lombok for the GoRest API under the "com.user.api" package in the "User.java" class.
	        3: We will use the existing User.java class to create the user.
	        4: First, create a new user. You can copy the existing code from the "CreateUserTestWithLombok.java" class 
	           up to the point where the user is created and the resource ID is fetched and stored.
	        5: To update the existing user, use the setter methods already available in the User.java class.
	           Update the following user details:
	               Name:   Sabawoon Yuonus
	               Status: inactive
	               Gender: remains male
	               Email:  will be generated automatically
	           Finally, pass the updated User object reference variable to the .body() method.
	           
	        Note: Perform the required updates before calling the given() method in the PUT request.
	        6: After the PUT call, perform the following assertions:
	               Status Code: 200
	               Status Line: Verify the expected status line.
	               Response Body:
	                   - User ID (using the Hamcrest Matcher library)
	                   - Updated user name
	                   - Updated user status
	        7: Run the test and verify the results.
	        Test Run Result:
	        When you run the test for the first time, the ID value in the console will be printed as:
	               "id": null
	        Why does this happen?
	        The User.java class has five instance variables, including: private Integer id;
	        When we create an object of the User.java class, the default value of an Integer variable is null because we 
	        are not initializing the id in the constructor.
	        However, if we had declared the variable using the primitive int data type instead of Integer, its default value would be 0.
	
	        Solution:
	        To solve this issue, we can use the @JsonInclude annotation with JsonInclude.Include.NON_NULL.
	        This annotation tells Jackson to ignore any instance variable whose value is null during JSON serialization.
	        As a result, the ID field will not be included in the JSON request body when its value is null.
	        Example:
	               @JsonInclude(JsonInclude.Include.NON_NULL)
	        Note: The annotation only prevents null fields from being included in the JSON request body. It does not initialize the 
	        ID variable or assign a value to it.
        */
		
		// Creating the User --- POST CALL
			RestAssured.baseURI = "https://gorest.co.in";
			User user = new User("Sabawoon", getRandomEmailId(), "male", "active");
			Response response = given().log().all()
				.contentType(ContentType.JSON)
				.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
				.body(user) // Serialization happens here
			.when().log().all()
				.post("public/v2/users");
			
			// Fetching the id from the response
			int userId = response.jsonPath().get("id");
			System.out.println("User ID: " + userId);
			System.out.println("-------------------------------------------------------");
			
		// PUT Call -- Updating the Existing Users
			user.setName("Sabawoon Yuonus");
			user.setStatus("inactive");
			
			given().log().all()
			.contentType(ContentType.JSON)
			.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
			.body(user) // Serialization happens here
		.when()
			.put("public/v2/users/" + userId)
				.then().log().all()
					.assertThat()
						.statusCode(200)
							.and()
								.body("id", equalTo(userId))
									.and()
										.body("name", equalTo(user.getName()))
											.and()
												.body("status", equalTo(user.getStatus()));
			
		
	}

}
