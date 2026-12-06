package com.product.api;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import tools.jackson.databind.ObjectMapper;

public class ProductAPITest {
	
	@Test
	public void getProductTest_WithPOJO() {
		RestAssured.baseURI = "https://fakestoreapi.com";
		Response response = given()
			.when()
				.get("/products");

		/* 		JSON to POJO Mapping (De-serialization)
		 	For de-serialization, we will use the Jackson API. From the Jackson API, we will use the ObjectMapper class.
		 	This class will help us convert the JSON response into a Java object (POJO).
		 	First, create an object of the ObjectMapper class.
		 */
		ObjectMapper mapper = new ObjectMapper(); // Import it from jackson.databind
		// ProductResponse product = mapper.readValue(response.getBody().asString(), ProductResponse.class);
		/* Line above will throw the following exception:
		   tools.jackson.databind.exc.MismatchedInputException: Cannot deserialize value of type `com.product.api.ProductResponse` from Array value (token `JsonToken.START_ARRAY`)

		 	Why does this exception occur?
		 	Because the response body returned by the Fake Store API is a JSON array, not a single JSON object.
		 	Solution: Use an array on both sides of the mapping. In other words, specify ProductResponse[].class instead of ProductResponse.class.
		 	
		 	Remember this important mapping:
				:: JSON Object { } --> Java POJO object.
				:: JSON Array [ ] --> Java array of POJO objects.
		 */
		ProductResponse product[] = mapper.readValue(response.getBody().asString(), ProductResponse[].class);
		
		// Now, let's iterate through the array. The data type of each element in the array is ProductResponse.
		// For example, when we declare String names[] = {"", "", ""}, we use String as the data type in the for-each loop.
		for(ProductResponse p : product) {
			System.out.println("ID: " + p.getId());
			System.out.println("Title: " + p.getTitle());
			System.out.println("Price: " + p.getPrice());
			System.out.println("Description: " + p.getDescription());
			System.out.println("Category: " + p.getCategory());
			System.out.println("Image: " + p.getImage());
			// Printing the rating part: How will you print that?
			System.out.println("Rate: " + p.getRating().getRate());
			System.out.println("Count: " + p.getRating().getCount());
			System.out.println("------------------------");
		}
	}
	
	/*		Observation
	 	Do we really need to use de-serialization when we can retrieve the same information using JSONPath queries?
	 	Both approaches are valid and useful. As your instructor, I am covering both approaches because you may join 
	 	an organization where the team uses JSONPath queries, while another organization may use de-serialization.
	 	Therefore, it is important to understand both approaches so that you are comfortable working with either one.
	 	
	 	Which approach is the industry standard?
	 	JSONPath is generally more common for extracting individual response values and performing straightforward validations. 
	 	POJO de-serialization is preferred when working with complex response structures or when you need to reuse response data.
		There is no single mandatory industry standard. The choice depends on the test framework and project requirements.
	 */
	
	

}
