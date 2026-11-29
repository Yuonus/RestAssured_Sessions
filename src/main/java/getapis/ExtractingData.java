package getapis;

import org.testng.annotations.Test;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import java.util.List;

public class ExtractingData {
 
    // ==========================================
    // PART 1: EXTRACTING SINGLE ITEMS
    // ========================================== 
	@Test
	public void getProductDataAPI_With_Extract_Body() {
		baseURI = "https://fakestoreapi.com";
		 // Notice we save it to a Response object instead of chaining .then()
		Response response = given().log().all()
			.queryParam("limit", 5)
				.when().log().all()
					.get("/products");
		
		JsonPath js = response.jsonPath(); // why should we write the jsonPath() method here?
		// Because it translates the raw HTTP response string into an object that Java can easily search through!
		// Get the id of the first product
		int firsProductId = js.getInt("[0].id");
		System.out.println("First Product ID is: " + firsProductId);
		// Get the title of the first product
		String firsProductTitle = js.getString("[0].title");
		System.out.println("First Product Title is: " + firsProductTitle);
		// Get the price of the first product
		double firstProductPrice = js.getDouble("[0].price");
		System.out.println("First Product Price is: " + firstProductPrice);
		// Extracting count = 120.
		int ratingCount = js.getInt("[0].rating.count");
		System.out.println("First Product rating count is: " + ratingCount);
		
		/*
		 	1: getInt() and getString() --> These method take the path of the property you are trying to capture
		 	2: getDouble() is preferred over the getFloat() method
		 */
		
	}
	
	// Second part:
    // Collect all the IDs from the entire response.
    // Collect all the titles from the entire response.
    // Collect all the rates from the entire response.
    // Collect all the rating counts from the entire response.
    // Loop through all the ID, title, rate, and count lists and print their values.
	@Test
	public void getProductDataAPI_With_Extract_Body_witharray() {
		baseURI = "https://fakestoreapi.com";
		
		Response response = given().log().all()
			// .queryParam("limit", 5)
			.queryParam("limit", 10)
				.when().log().all()
					.get("/products");
		
		JsonPath js = response.jsonPath(); 
		// Collecting all the IDs from the entire response
		List<Integer> idList = js.getList("id");
		System.out.println("Total number of IDs fetched: " + idList.size());
		
		// Collecting all the Titles from the entire response
		List<Integer> titleList = js.getList("title");
		System.out.println("Total number of Titles fetched: " + titleList.size());
		System.out.println("The Title Texts: ");
		System.out.println(titleList);
		
        // Although we have selected Integer as the data type, it still prints the correct title text.
        // This happens because Rest Assured is smart enough to understand that we are trying to fetch the titles.
		// And Rest Assured internally identifies the title values, but we should still define the correct data type.
        // However, the correct approach is to use the proper data type.
		System.out.println("==========================================");
		List<String> titleLists = js.getList("title");
		System.out.println("Total number of Titles fetched: " + titleLists.size());
		System.out.println("The Title Texts: ");
		System.out.println(titleLists);
		
		// Collecting all the rating count from the entire response
		// List<Float> rateList = js.getList("rating.rate");
		// List<Object> rateList = js.getList("rating.rate"); // Solution 1
		List<Float> rateList = js.getList("rating.rate", Float.class); // Solution 2: Here, we are asking our code to store all the ratings in Float format.
        // For ID = 7, the value 3 will be stored as 3.0.
		System.out.println("Total number of rates fetched: " + rateList.size());
		System.out.println("All the rates are: " + rateList);
		
		// Collecting all the rating count from the entire response
		List<Integer> countList = js.getList("rating.count");
		System.out.println("Total number of rating counts fetched: " + countList.size());
		System.out.println("All the ratign counts are: " + countList);
		
		System.out.println("===================Looping IDs, Titles, Rates, and Counts ===============");
		// Looping IDs
		for(int i = 0; i<idList.size(); i++) {
			int id = idList.get(i);
			String title = titleLists.get(i);
			// float rate = rateList.get(i);
			// Object rate = rateList.get(i); // First Solution
			float rate = rateList.get(i); // Second Solution
			int count = countList.get(i);
			System.out.println("ID: " + id + " " + "Title: " + title + " " + "Rates: " + rate + " " + "Counts: " + count);
		}
		 // Observation:
        // As we have passed limit=5 in the query parameter, the API fetches only five products.
        // However, if we change limit=5 to limit=10, it will fetch ten products.
        // For the product with ID 7, the rating value is 3, which is an Integer.
        // But in our code, we are trying to store it as a Float. Will our logic work in this specific scenario?
        // No, it will not work and will throw:
        // ClassCastException: class java.lang.Integer cannot be cast to class java.lang.Float.

        // To solve this, we can store the values using the Object data type.

        // Second Solution: Use the second variation of the getList() method.
        // getList(String path, Class<T> genericType): List<T> - JsonPath
        // This method accepts both the property path and the explicit generic type.

        // Points to be careful about:
        // The second approach is not always recommended because it converts whole integer values into decimal values by adding .0.
        // This can cause discrepancies when comparing the API response with the UI.
        // For example, if the UI displays 3 and we use the second approach, the value will be extracted as 3.0.
        // If we compare these values directly, our test might fail.
        // Therefore, always prefer the Object approach when the response contains mixed numeric data types.
		
	}
}
