package getapis;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*; 
import static org.hamcrest.Matchers.*;

public class GETAPIWithBDD {
	
	@Test 
	public void getProductsTest() {
		// RestAssured.given(); // to not keep repeating the RestAssured -- use the static import
		given()
			.when()
				.get("https://fakestoreapi.com/products")
					.then()
						.assertThat()
							.statusCode(200)
								.contentType(ContentType.JSON)
									.header("Server", "cloudflare");
		/* 		What kind of pattern that is?
		 	1: First of all, this is using a BDD format, and it is a chain pattern. Chain pattern is called "Builder pattern"
		 	2: Builder Pattern: This pattern means each and every method is giving you the current class object.
		 	
		 	So how will you print all the required data to the console?
		 	Since it is a chain method and you cannot write system.out method in the middles, and you cannot store it in a variable and then print 
		 	it because it will break the chain. So, the way around is to write .log() & .all() methods after given, when, then. 
		 	We can also add the .and method to separate the assertions.
		 */

		
	}
	
	@Test
	public void getProducts_Print() {
		// RestAssured.given(); // to not keep repeating the RestAssured -- use the static import
		given().log().all()
			.when().log().all()
				.get("https://fakestoreapi.com/products")
					.then().log().all()
						.assertThat()
							.statusCode(200)
									.and()
										.contentType(ContentType.JSON)
											.and()
												.header("Server", "cloudflare")
													.and()
														.body("$.size()", equalTo(20))
															.and()
																.body("id", is(notNullValue()))
																	.and()
																		.body("title", hasItem("Mens Cotton Jacket"));
	}

}







