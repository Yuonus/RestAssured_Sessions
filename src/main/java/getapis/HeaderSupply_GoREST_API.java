package getapis;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*; 
import static org.hamcrest.Matchers.*;

public class HeaderSupply_GoREST_API {

	@Test
	public void getUserAPITest() {
		// RestAssured.baseURI = "https://gorest.co.in"; --> Since we have statically imported everything from RestAssured class we dont need to explicitly mention the class name
		baseURI = "https://gorest.co.in";
		
		given().log().all()
			.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
				.when().log().all()
					.get("/public/v2/users") // We can also put complete URL here
						.then().log().all()
							.assertThat()
								.statusCode(200)
									.and()
										.contentType(ContentType.JSON)
											.and()
												.body("$.size()", equalTo(10));
		
	/*			Points to Remember 
	 	1: We can use complete URL in the get() call
	 		.get("https://gorest.co.in/public/v2/users"
	 	2: The return type of calls after .when() method is always "Response"
	 */
	}
	
	@Test
	public void getProductDataAPIWithQueryParamTest() {
		baseURI = "https://fakestoreapi.com";
		
		given().log().all()
			.queryParam("limit", 5)
			.queryParam("name", "Sabawoon") // Just to show we can add multiple query parameters
				.when().log().all()
					.get("/products") // we don't need to use the query params "?limit=5" here as they are handled in the given() 
					.then().log().all()
					.assertThat()
					.statusCode(200)
					.and()
					.contentType(ContentType.JSON);
	}

}
