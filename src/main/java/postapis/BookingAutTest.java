package postapis;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import java.io.File;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;

public class BookingAutTest {

	// Extracting the token
	@Test
	public void getBookingAuthTokenTest_With_JSON_String() {
		// This is Basic Authentication, where we pass the username and password. (We have already covered this in the manual testing section.)
		baseURI = "https://restful-booker.herokuapp.com";
		String tokenId = given()
			.contentType(ContentType.JSON)
			.body("{\r\n"
					+ "    \"username\": \"admin\",\r\n"
					+ "    \"password\": \"password123\"\r\n"
					+ "}")
			.when()
				.post("/auth")
					.then()
						.assertThat()
							.statusCode(200)
								.extract()
									.path("token");
		System.out.println("Extracted Token ID: " + tokenId);
		Assert.assertNotNull(tokenId);
			
		/*  Why does Java provide backward slashes ()?
			A: The backward slash is an escape character. Without it, Java may interpret
			   certain characters (such as double quotes) as the end of the String.
	
			.path("token"); --> The return type of the path() method is Object.
			As we know, Object can hold different types of data, so how do we know
			which exact data type it returns?
	
			If you look at the Postman response, the token value is returned inside
			double quotes (""). This indicates that the returned value is a String.
	
			Therefore, we can store the extracted token directly in a String variable
			called tokenId.
			
			extract() Method: Extracts specific information from the API response.
			path() Method: Extracts a specific value from the response body using its JSON path.
			
			Q: Is this a recommended approach for adding the request body/payload?
			What if tomorrow I have a much bigger payload? 
			Or what if I want to add more properties? Then I have to worry about escape sequences, string concatenations, etc.
			So, what is the solution?
			We can supply the payload to the body in the form of an external JSON file.
			This approach makes the code look cleaner and avoids hardcoding the entire JSON payload directly into the Java code
			===========================================================================
				Creating the .json File
				1. Where should we create the JSON file?
				Since a .json file is not a Java file, we should not create it under src/main/java or src/test/java.
				
				So, where should we create it?
				We should create it under the src/test/resources folder.
				under src/test/resources create the Folder and JSON File
				Under src/test/resources, create a folder named data.
				Under the data folder, create a file named basic.json.
				Paste the following JSON body into the newly created file:
					{
					    "username": "admin",
					    "password": "password123"
					}
				Save the file.
				3. Provide the JSON File Path in Your Test Case
				In your test case (@Test method), provide the path of the JSON file.
				
				First, create an object of the File class and import it from the java.io package.
				To capture the file path:
				Right-click on the JSON file.
				Select Properties.
				Find Path.
				Copy the path up to the project-relative location: /src/test/resources/data/basic.json
				Please don't forget to add . before the path: --> ./src/test/resources/data/basic.json
			  ============================================================================================
		*/
		
	}
	
	@Test
	public void getBookingAuthTokenTestWithJSON_File() {
		// This is Basic Authentication, where we pass the username and password. (We have already covered this in the manual testing section.)
		baseURI = "https://restful-booker.herokuapp.com";
		String tokenId = given()
			.contentType(ContentType.JSON)
			.body(new File("./src/test/java/data/basicAuth.json"))
			.when()
				.post("/auth")
					.then()
						.assertThat()
							.statusCode(200)
								.extract()
									.path("token");
		System.out.println("Extracted Token ID: " + tokenId);
		Assert.assertNotNull(tokenId);
		
	}
	
/*		POJO Class Rules
 	Plain Old Java Object
 	1: Is an independent class
 	2: Cannot extend other classes
 	3: Cannot implement other interfaces
 	4: POJO class must be public
 	5: Instance variables must be private --> Encapsulation 
 	6: Should use public get() and set() (Getter and Setter) to access the private variables
 	7: Must have a public default constructor
 
 Uses: ?
 	a: Serialization
 	b: De-serialization
 Serialization
 	:: AKA Marshalling
 	:: Conversion of the Java object (POJO) to JSON or XML formats
 	:: Y the conversion?
 		A: So it can be sent over the internet -- because internet speaks with JSON not Java objects
 Des-erialization:
 	:: AKA unmarshalling
 	:: Reverse of the marshalling -- JSON to POJO
 
 */

}
