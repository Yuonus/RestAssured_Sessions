package com.user.api;

import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import tools.jackson.databind.ObjectMapper;

public class CreateUserTestWithLombok {
	
	public static String getRandomEmailId() {
		 return "sabawoon" + System.currentTimeMillis() + "@stech.com";
		// We can also use the Java inbuilt UUID class
		// return "sabawoon" + UUID.randomUUID() + "@stech.com";
	}
	
	@Test
	public void createUserTest() {
		RestAssured.baseURI = "https://gorest.co.in";
		
	    /*
	     Creating an object of the "User" class: Please call the User.java class argument constructor:
	     Now, here is the problem: the object also requires an Integer id.
	     However, we don't need the id when creating a user because the ID will be generated automatically on the server side.

	     How should we tackle this problem?
	     The solution is to create our own custom argument constructor in the
	     User.java class that ignores the "id" property. This will allow us to create a User object without passing the id.

	     So, go back to the User.java class and create your custom constructor.
	     After creating the constructor, come back here and see what kind of suggestions you get.
	     When you type:
	     User user = new User... Press Ctrl + Space to see the available constructor suggestions.
	     You will get two suggestions:
		     1. One constructor that requires the id.
		     2. Another constructor that does not require the id.
	     We will select the second one because we don't need to provide the id
	     when creating a new user. The server will generate it automatically.
	    */

		// User user = new User("Sabawoon", "sabawoon4@stech.com", "male", "active");
		User user = new User("Sabawoon", getRandomEmailId(), "male", "active");
		Response response = given()
			.contentType(ContentType.JSON)
			.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
			.body(user) // Serialization happens here
		.when()
			.post("public/v2/users");
		
		// Fetching the id from the response
		int userId = response.jsonPath().get("id");
		System.out.println("User ID: " + userId);
		
		// Add some validations before the GET Call
		
		// GET API to get the same user
		Response getResponse = given()
		.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
			.when().log().all()
				.get("/public/v2/users/" + userId);
		/*			De-Serialization should start here
		 	1: We have extracted the response. --> getResponse
		 	2: Now we have to convert the JSON response body into POJO. (2: Now we need to de-serialize the JSON response body into a POJO.)
		 		Deserialization is the process of converting JSON into a Java object (POJO).
				Serialization is the reverse: converting a Java object into JSON.
			3: We will use the ObjectMapper class from the Jackson library to perform de-serialization.
			4: With ObjectMapper, we will use User.class because the response body contains a single JSON object, not a JSON array.
				{
				    "id": 8730714,
				    "name": "Sabawoon Yuonus",
				    "email": "Sabawoon.Yuonus.826@stech.com",
				    "gender": "male",
				    "status": "active"
				}
			Note: In the previous lecture, we used className[].class (User[].class) because the response body contained a JSON array.
			5: The readValue() method returns an object of the User class, which we can store in a User class reference variable named userRes.
				The readValue() method deserializes the JSON response body into an object of the User class.
   				We can then store that object in a User class reference variable named userRes.
   				
   				One important technical clarification:
					getResponse.getBody().asString() retrieves the JSON response body as a String.
					User.class tells Jackson what Java class to map the JSON data into.
					readValue() performs the deserialization and returns a User object.
					userRes holds the reference to that newly created User object.
			
			As stated in our architecture:
			Now we have two objects of the User class in this test:
				1: User user = new User();
				2: User userRes = mapper.readValue(getResponse.getBody().asString(), User.class);
			We also have two reference variables:
			user: Holds the reference to the User object that we created to provide the request body when sending the POST request.
			userRes: Holds the reference to the User object created during deserialization of the GET response body.
			
			 In other words:
			    :: user represents the request payload.
				:: userRes represents the response payload.
		 */
		ObjectMapper mapper = new ObjectMapper();
		User userRes = mapper.readValue(getResponse.getBody().asString(), User.class); // de-serialization happened here
		System.out.println("\tID: " + userRes.getId() +"\n"+ "\tEmail: " + userRes.getEmail() + 
				"\n" + "\tGender:" + userRes.getGender() + "\n" + "\tStatus: " + userRes.getStatus());
		
		// Assertions
		Assert.assertEquals(user.getName(), userRes.getName());
		Assert.assertEquals(userId, userRes.getId());
		Assert.assertEquals(user.getEmail(), userRes.getEmail());
		Assert.assertEquals(user.getStatus(), userRes.getStatus());
		
		// Assert.assertEquals(user.getName(), userRes.getName());
		// This means: user.getName()--> user name during creation
		// userRes.getName() --> User name fetched from the response
	}
	
	@Test
	public void createUser_WithBuilderPattern_Test(){
		RestAssured.baseURI = "https://gorest.co.in";
		
		/*  
			 Notes:
				1: In the Builder Pattern, we are not going to create the object of the User class
				   the same way we did in the previous test:
					User user = new User("Sabawoon", getRandomEmailId(), "male", "active");
				How will we do it then?
				2: Simply start with "new User" and don't use parentheses. Instead, use the dot operator.
				   After the dot operator, you will get the "UserBuilder()" method because of the @Builder annotation used in 
				   the User class: new User.UserBuilder();
				3: After step 2, assign or define the values for the class attributes or variables from the User class. At the end, 
				   use the .build() method.
				4: The .build() method will return an object of the User class: (User com.user.api.User.UserBuilder.build())
				   Store the returned object inside a reference variable of the User class.
				5: Run the test.
				
				Note:
				Some companies create objects using the Builder Pattern, and I wanted to cover
				this approach so that you guys can become familiar with it.
				Question:
				Which method do you prefer?
					a: Traditional Constructor Approach -- User user = new User("Sabawoon", getRandomEmailId(), "male", "active");
					b: Creating the object using the Builder Pattern.
				Both approaches are good, and each has its own advantages.
				The traditional constructor approach is simple and works well when we have only a few attributes to initialize.
				However, when dealing with classes that have multiple attributes, the Builder Pattern can make object creation more 
				readable, flexible, and easier to maintain.
				
				In API automation, we frequently work with request payloads containing multiple attributes. Therefore, 
				understanding the Builder Pattern can be very useful when working on real-world projects.
				There is no rule that says we must always use one approach over the other. We should choose the approach 
				based on the complexity and requirements of our application.	
					
		 */

		User user = new User.UserBuilder()
			.name("Sabawoon")
			.email(getRandomEmailId())
			.status("active")
			.gender("male")
			.build();
		
		Response response = given()
			.contentType(ContentType.JSON)
			.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
			.body(user) // Serialization happens here
		.when()
			.post("public/v2/users");
		
		// Fetching the id from the response
		int userId = response.jsonPath().get("id");
		System.out.println("User ID: " + userId);
		
		// Add some validations before the GET Call
		
		// GET API to get the same user
		Response getResponse = given()
		.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
			.when().log().all()
				.get("/public/v2/users/" + userId);
		
		ObjectMapper mapper = new ObjectMapper();
		User userRes = mapper.readValue(getResponse.getBody().asString(), User.class); // de-serialization happened here
		System.out.println("\tID: " + userRes.getId() +"\n"+ "\tEmail: " + userRes.getEmail() + 
				"\n" + "\tGender:" + userRes.getGender() + "\n" + "\tStatus: " + userRes.getStatus());
		
		// Assertions
		Assert.assertEquals(user.getName(), userRes.getName());
		Assert.assertEquals(userId, userRes.getId());
		Assert.assertEquals(user.getEmail(), userRes.getEmail());
		Assert.assertEquals(user.getStatus(), userRes.getStatus());
		
	}

}
