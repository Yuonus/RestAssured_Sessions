package specificationconcept;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*; 
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;
import static org.hamcrest.Matchers.*;

public class ResponseSpecBuilderTest {
	
	public static ResponseSpecification getCommonResponseSpecification() {
		ResponseSpecification responseSpec = new ResponseSpecBuilder()
		.expectContentType(ContentType.JSON)
		.expectStatusCode(200)
		.expectHeader("Server", "cloudflare")
		.build();
		return responseSpec;
	}
	
	@Test
	public void get_user_responseSpec_Test() {
		// I don't need to use the RestAssured class name before baseURI because I have 
		// statically imported everything from RestAssured using: --> import static io.restassured.RestAssured.*;
		baseURI = "https://gorest.co.in";
		given()
			.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
				.when()
					.get("/public/v2/users")
						.then()
							.assertThat()
								.spec(getCommonResponseSpecification());
	}
	// Response Specification for 401 unauthorized code
	// We will not get any response in case of failure so we will remove ".expectContentType(ContentType.JSON)" this part
	public static ResponseSpecification getCommonResponseSpecification_401Unauthorized() {
		ResponseSpecification responseSpec = new ResponseSpecBuilder()
		.expectStatusCode(401)
		.expectHeader("Server", "cloudflare")
		.build();
		return responseSpec;
	}
	
	// To get 401 code -- make your token incorrect
	@Test
	public void get_user_responseSpec_401_unauthorizedTest() {
		baseURI = "https://gorest.co.in";
		given().log().all()
			.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8_stech")
				.when().log().all()
					.get("/public/v2/users")
						.then().log().all()
							.assertThat()
								.spec(getCommonResponseSpecification_401Unauthorized());
	}
	
	// The above two Response Specifications only handled the status code and response headers. 
	// To handle the response body, we can also create a Response Specification to bundle common response body validations and reuse them across test cases.
	
	public static ResponseSpecification getCommonResponseSpecification_withBody() {
		ResponseSpecification responseSpec = new ResponseSpecBuilder()
		.expectContentType(ContentType.JSON)
		.expectStatusCode(200)
		.expectHeader("Server", "cloudflare")
		.expectBody("$.size()", equalTo(10)) // GOREST API by default has 10 users
		.expectBody("id", hasSize(10)) // There are 10 IDs
		.build();
		return responseSpec;
	}

	@Test
	public void get_user_responseSpec_Test2() {
		baseURI = "https://gorest.co.in";
		given()
			.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
				.when()
					.get("/public/v2/users")
						.then()
							.assertThat()
								.spec(getCommonResponseSpecification_withBody());
	}
}
