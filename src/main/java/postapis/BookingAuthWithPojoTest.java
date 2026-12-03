package postapis;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojo.Credentials;

public class BookingAuthWithPojoTest {
	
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
	
	@Test
	public void getBookingAuthTokenTest_With_JSON_String() {
	    // This is an example of Basic Authentication, where we provide a username and password.
	    // (We have already covered this concept in the manual testing section with postman.)
		baseURI = "https://restful-booker.herokuapp.com";
		Credentials cred = new Credentials("admin", "password123");
		
		String tokenId = given()
			.contentType(ContentType.JSON)
		    // Use body(Object object) method of RequestSpecification that accepts a Java object (POJO) and automatically serializes it into JSON or XML, and sends it as the request body.
			.body(cred)
			.when()
				.post("/auth")
					.then()
						.assertThat()
							.statusCode(200)
								.extract()
									.path("token");
		System.out.println("Extracted Token ID: " + tokenId);
		Assert.assertNotNull(tokenId);
		
		
	    /*
		      Why do we need getters and setters in the Credentials class when we are not
		      explicitly using them in this test class?
		     
		      Answer:
		      In this particular POST request, the API returns only the Token ID.
		      Therefore, we do not directly see the usage of getters and setters in this example.
		     
		      However, consider a scenario where an API returns the username and password
		      as part of its response. In that case, getters and setters become useful
		      for accessing and modifying the values of the Java object's fields.
		     
		      To better understand their purpose and effectiveness, let's explore another example.
	     */
		
	}

}
