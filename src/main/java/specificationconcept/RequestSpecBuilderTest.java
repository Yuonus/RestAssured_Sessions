package specificationconcept;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class RequestSpecBuilderTest {

	public static RequestSpecification getCommonRequestSpecification() {
		RequestSpecification requestSpec = new RequestSpecBuilder()
				.setBaseUri("https://gorest.co.in")
				.setContentType(ContentType.JSON)
				.addHeader("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
				.build();
		return requestSpec;
	}

	@Test
	public void getUser_With_Request_Spec() {
		 // RequestSpecification requestSpec = new RequestSpecBuilder()
		// .setBaseUri("https://gorest.co.in")
		 	// .setContentType(ContentType.JSON)
		 		// .addHeader("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8")
		 			// .build(); // .build() concept is similar to the Actions class we studied inSelenium

		// Writing your code
		RestAssured.given().log().all()
		// .spec(requestSpec)
			.spec(getCommonRequestSpecification())
				.get("/public/v2/users")
					.then().log().all()
						.statusCode(200);
		
		/*
		 1: Now, the good thing about Request Specification is that we can wrap the code into a utility method and reuse it in any test case whenever needed.
		 2: We will create one static method and move the entire code into that static method. 
		    Why a static method? Because I don't want to create an object of the class in order to access the method.
		 3: First, work without using a static method.
		 4: Then, use the static method in "getUser_With_Request_Spec()" and in another test case as well.
		 */
	}
	
	// Automating API -- Fetching a specific user using query parameter
	@Test
	public void getUser_With_Param_Request_Spec() {
		RestAssured.given().log().all()
			.queryParam("name", "sabawoon")
			.queryParam("status", "active")
				.spec(getCommonRequestSpecification())
					.get("/public/v2/users")
						.then()
							.statusCode(200);
	}
	
	
}
