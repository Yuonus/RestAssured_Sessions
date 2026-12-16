package schemavalidation;

import java.io.File;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
public class SchemaValidationTest {
	
	/* Requirements for Schema Validation Testing

	1: We need to have a JSON Schema to perform schema validation.
	   How to generate a JSON Schema?
	   a: Send a POST request to the GoREST API using Postman.
	      (Make sure to include the request body, Authorization token, and POST method.)
	      Note: Pass the request body from the JSON file that you will create
	      For rest assured add your request body --> under the src/test/resources folder, add JSON file named adduser.json.
	      Remember that we generate the JSON Schema from the RESPONSE BODY, not from the REQUEST BODY.
	   b: Copy the response body returned by the POST request.
	   c: Open one of the following online JSON Schema generator tools:
	      https://transform.tools/json-to-json-schema
	      https://www.freeformatter.com/json-schema-generator.html
	   d: Paste the copied response body into one of the above online converters to generate the JSON Schema.
	   e: Copy the generated JSON Schema and create folder named shcemavalidation under src/test/resources and add the file named createuserschema.json.
	      Paste the copied JSON Schema into this file.
	   f: Add the json-schema-validator library to your pom.xml file so that you can use the matchesJsonSchemaInClasspath() method
	      to validate the API response against the JSON Schema.
	   g: Use matchesJsonSchemaInClasspath() to validate the POST response against the generated JSON Schema.
	     
	      Note: The schema file must be placed under src/test/resources so that it is available on the test classpath.
	      If you place the schema file under src/test/java or src/main/java and try to access it using matchesJsonSchemaInClasspath(),
	      you may encounter the following exception:
	      IllegalArgumentException: Schema to use cannot be null.
	      Why?
	      Because src/test/java and src/main/java are source-code directories.
	      They are not the recommended locations for storing resources that need to be loaded from the classpath.
	      Solution:
	      Place your JSON Schema file under src/test/resources and reference it using its classpath-relative path.
	*/
	
	@Test
	public void createUserAPISchemaValidationTest() {
		
		RestAssured.baseURI = "https://gorest.co.in";
				given().log().all()
					.contentType(ContentType.JSON)
					.body(new File("./src/test/resources/data/adduser.json"))
					.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
				.when().log().all()
					.post("public/v2/users")
				.then().log().all()
				.assertThat()
					.statusCode(201)
					.and()
					.assertThat()
					// .body(matchesJsonSchemaInClasspath("./src/test/resources/data/createuserschema.json")); 
					
					/* This method comes from the json-schema-validator library.
					Note: If your schema.json file is placed under either src/test/java or
					src/main/java, you may encounter the following exception:
					IllegalArgumentException: Schema to use cannot be null
					Why?
					Because these directories are intended for Java source code and are not
					the recommended locations for resources that need to be loaded from the test class path.
					or in simple language -- both src/test/java and src/main/java are not part of the class paths.
					Solution:
					You will need to place your schema.json file under src/test/resources
					so that matchesJsonSchemaInClasspath() can locate and load it.
					Pass only the classpath-relative path --> "data/createuserschema.json"
					if you included the complete path: "./src/test/resources/data/createuserschema.json"
					You will still get the exception. So, remember --> (no ./src/test/resources/ prefix and no leading slash):
					*/
					.body(matchesJsonSchemaInClasspath("data/createuserschema.json")); 
	}
	
	@Test
	public void getUsersSchemaTest() {
		
		RestAssured.baseURI = "https://gorest.co.in";
				given().log().all()
					.contentType(ContentType.JSON)
					.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
				.when().log().all()
					.get("public/v2/users")
				.then().log().all()
				.assertThat()
					.statusCode(200)
					.and()
					.assertThat()
					.body(matchesJsonSchemaInClasspath("data/getusersschema.json")); 
	}
	
	@Test
	public void getUsersSchemaTest_Validation() {
		
		RestAssured.baseURI = "https://gorest.co.in";
				Response response = given().log().all()
					.contentType(ContentType.JSON)
					.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
				.when().log().all()
					.get("public/v2/users");
				
			    response.then().log().all()
		        .statusCode(200)
		        .contentType(ContentType.JSON)
		        .body(not(empty()))
		        .body(matchesJsonSchemaInClasspath("data/getusersschema.json"));
			    
			 // Verify response is an array
			    List<Map<String, Object>> users = response.jsonPath().getList("$");

			    Assert.assertFalse(users.isEmpty(), "Users list should not be empty");

			    // Verify multiple users are returned
			    Assert.assertTrue(users.size() > 1, "Response should contain multiple users");

			    // Validate required fields for each user
			    for (Map<String, Object> user : users) {
			        Assert.assertNotNull(user.get("id"));
			        Assert.assertNotNull(user.get("name"));
			        Assert.assertNotNull(user.get("email"));
			        Assert.assertNotNull(user.get("gender"));
			        Assert.assertNotNull(user.get("status"));
			    }

	}


}


