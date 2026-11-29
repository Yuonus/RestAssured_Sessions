package postapis;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
public class OAuth2Test {
	
	// Task: Get the flight information -- but without first creating the token you will not be able to get the flight information
	
	@Test
	public void getFlightInfoTest() {
		baseURI = "https://demo.totalshiftleft.ai";
		
		// 1: POST CALL - Getting the access_token
		String accessToken = given()
			.header("Content-Type", "application/x-www-form-urlencoded")
			.formParam("grant_type", "client_credentials")
			.formParam("client_id", "sandbox-client")
			.formParam("client_secret", "sandbox-secret")
		.when()
			.post("/auth/oauth/token")
		.then()
			.assertThat()
				.statusCode(200)
				.extract()
				.path("access_token");
		System.out.println("Access Token: " + accessToken);
		
		// 2: Getting the request info -- GET Call
		given().log().all()
		.header("Authorization", "Bearer " + accessToken)
			.when().log().all()
				.get("/auth/protected/oauth2")
					.then().log().all()
						.assertThat()
							.statusCode(200)
							.and()
							.statusLine("HTTP/1.1 200 OK")
							.and()
							.time(lessThan(1000L))
							.and()
							.body("success", equalTo(true))
						    .body("data.authenticated", equalTo(true))
						    .body("data.scheme", equalTo("oauth2"))
						    .body("data.received.bearer_token", equalTo(accessToken))
						    .body("data.received.authorization",
						          equalTo("Bearer " + accessToken));
	}

}
