package Assignments;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class CombinedSpecTest {

	// 1. THE REQUEST BUILDER (The 'Given' Rules)
	public static RequestSpecification getCommonRequestSpec() {
		return new RequestSpecBuilder()
				.setBaseUri("https://gorest.co.in")
				.setBasePath("/public/v2")
				.addHeader("Authorization", "Bearer VALID_TOKEN_HERE")
				.setContentType(ContentType.JSON)
				.build();
	}

	// 2. THE RESPONSE BUILDER (The 'Then' Rules)
	public static ResponseSpecification getCommonResponseSpec() {
		return new ResponseSpecBuilder()
				.expectStatusCode(200)
				.expectContentType(ContentType.JSON)
				.expectHeader("Server", "cloudflare")
				.build();
	}

	// 3. THE CLEAN TEST

	@Test
	public void getUsersWithCombinedSpecsTest() {
		// Look how clean this test is! All configuration is hidden away in the builders.
		given().log().all()
			.spec(getCommonRequestSpec()) // Inject Request Rules
				.when().log().all()
					.get("/users") // BaseURI and BasePath are automatically applied
						.then().log().all()
							.assertThat()
								.spec(getCommonResponseSpec()); // Inject Response Rules
	}

}
