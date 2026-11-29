package getapis;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
public class GETAPIRequestTestWithoutBDD {

	RequestSpecification request;

	@BeforeTest
	public void setup() {
		RestAssured.baseURI = "https://gorest.co.in";
		request = RestAssured.given();
		request.header("Authorization", "Bearer gorest_o6ABkncBA2o9g59Cm3Eo6IOlsxPyRoOMh10Y1eKVblL1S5qS8");
		request.header("Content-Type", "application/json");
	} 

	@Test
	public void getUsersAPITest() {
		Response response = request.get("/public/v2/users");
		// response -- now this response has the whole json response

		// 5. Fetch and validate the Status Code
		int statusCode = response.statusCode();
		System.out.println("Status Code: " + statusCode);
		Assert.assertEquals(statusCode, 200, "Status code validation failed!");

		// 6. Fetch and validate the Status Line
		String statusMessage = response.statusLine();
		System.out.println("Status Line: " + statusMessage);
		Assert.assertTrue(statusMessage.contains("200 OK"), "Status line validation failed!");

		// Printing the whole response automatically
		response.prettyPrint();

		// 9. Fetch and validate the Content-Type response header
		String contentType = response.header("Content-Type");
		System.out.println("Content-Type: " + contentType);
		Assert.assertEquals(contentType, "application/json; charset=utf-8", "Content-Type header validation failed!");

		// 10. Fetch all response headers
		Headers headers = response.headers();
		// Convert the Headers object into a List of Header objects
		List<Header> headersList = headers.asList();
		// 11. Print the total number of response headers
		System.out.println("------------------------------------");
		System.out.println("Number of available headers: " + headersList.size());

		// 12. Iterate through the headers and print their names and values
		for (Header h : headersList) {
			System.out.println(h.getName() + " : " + h.getValue());
		}

		System.out.println("------------------------------------");
			// 13. Validate three important response headers
		// Validate Content-Type
		Assert.assertTrue(headers.hasHeaderWithName("Content-Type"), "Content-Type header is missing!");
		// Validate Cache-Control
		Assert.assertTrue(headers.hasHeaderWithName("Cache-Control"), "Cache-Control header is missing!");
		// Validate Server
		Assert.assertTrue(headers.hasHeaderWithName("Server"), "Server header is missing!");
		System.out.println("All three important response headers are present.");

	}

	@Test
	public void getAllUsersWithQueryParameterAPITest() {
		// Handling query parameters
		request.queryParam("name", "Sabawoon");
		request.queryParam("status", "active");

		Response response = request.get("/public/v2/users");
		// Response response = request.get("/public/v2/users?name=sabawoon&status=active");

		// 5. Fetch and validate the Status Code
		int statusCode = response.statusCode();
		System.out.println("Status Code: " + statusCode);
		Assert.assertEquals(statusCode, 200, "Status code validation failed!");

		// 6. Fetch and validate the Status Line
		String statusMessage = response.statusLine();
		System.out.println("Status Line: " + statusMessage);
		Assert.assertTrue(statusMessage.contains("200 OK"), "Status line validation failed!");

		String responseBody = response.asPrettyString();
		System.out.println("Response Body:");
		System.out.println(responseBody);
	}

	@Test
	public void getAllUsersWithQueryParameter_WithHashMap_APITest() {
		// Handling query parameters with HashMap -- HashMap stores the values in key-value format
		Map<String, String> queryParamsMap = new HashMap<>();
		// To add the values in the HashMap use the put() method
		queryParamsMap.put("name", "Sabawoon");
		queryParamsMap.put("status", "active");
		request.queryParams(queryParamsMap);

		Response response = request.get("/public/v2/users");

		// 5. Fetch and validate the Status Code
		int statusCode = response.statusCode();
		System.out.println("Status Code: " + statusCode);
		Assert.assertEquals(statusCode, 200, "Status code validation failed!");

		// 6. Fetch and validate the Status Line
		String statusMessage = response.statusLine();
		System.out.println("Status Line: " + statusMessage);
		Assert.assertTrue(statusMessage.contains("200 OK"), "Status line validation failed!");

		response.prettyPrint();

		String responseBody = response.asPrettyString();
		System.out.println("Response Body:");
		System.out.println(responseBody);
	}
	


}
