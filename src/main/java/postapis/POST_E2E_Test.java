package postapis;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;

public class POST_E2E_Test {
	
	@Test
	public void createUserTest() {
		baseURI = "https://gorest.co.in";
		// First Step: Creating user
		int userId = given().log().all()
			.contentType(ContentType.JSON)
			.body(new File("./src/test/java/data/createUser.json")) // Create a JSON file named createUser.json
			.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8").
		when()
			.post("/public/v2/users").
		then().log().all()
			.assertThat()
				.statusCode(201)
				.and()
				.body("name", equalTo("Sabawoon Yuonus"))
				.extract()
				.path("id"); // id is without double quotes in the postman
		System.out.println("User ID: " + userId);
		
		// Second Step: Fetching the same user and validate it. GET Call
		given().log().all()
		.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
			.when().log().all()
				.get("/public/v2/users/" + userId) // We can also put complete URL here
					.then().log().all()
						.assertThat()
							.statusCode(200)
							.and()
							.statusLine("HTTP/1.1 200 OK")
							.and()
							.time(lessThan(2000L))
							.body("id", equalTo(userId));
	}
	
	// If you run the test for the second time it will fail -- because the email is taken
	// To resolve this we will have to supply the dynamic email using the UUID
	@Test
	public void createUserTest_DynamicEmail() throws IOException {
		baseURI = "https://gorest.co.in";
		
		// First Step: Creating user
		
        // DYNAMIC PAYLOAD GENERATION
        // 1. Generate a random email string using Java's UUID
        String randomEmail = "sabawoon_" + UUID.randomUUID().toString() + "@stech.com";
        // 2. Read the entire JSON file into a Java String
        String jsonBody = new String(Files.readAllBytes(Paths.get("./src/test/java/data/createUser.json")));
        // 3. Replace the placeholder in the String with our new random email
        jsonBody = jsonBody.replace("UNIQUE_EMAIL_HERE", randomEmail);
        
		int userId = given().log().all()
			.contentType(ContentType.JSON)
			.body(jsonBody) // Create a JSON file named createUser.json
			.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8").
		when()
			.post("/public/v2/users").
		then().log().all()
			.assertThat()
				.statusCode(201)
				.and()
				.body("name", equalTo("Sabawoon Yuonus"))
				.extract()
				.path("id"); // id is without double quotes in the postman
		System.out.println("User ID: " + userId);
		
		// Second Step: Fetching the same user and validate it. GET Call
		given().log().all()
		.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
			.when().log().all()
				.get("/public/v2/users/" + userId) // We can also put complete URL here
					.then().log().all()
						.assertThat()
							.statusCode(200)
							.and()
							.statusLine("HTTP/1.1 200 OK")
							.and()
							.time(lessThan(2000L))
							.body("id", equalTo(userId));
	}

}
