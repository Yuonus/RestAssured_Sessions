package json_path_validator;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.jayway.jsonpath.JsonPath;
import io.restassured.response.Response;

public class JsonPathTest {

	@Test
	public void getCircuitDataAPIWith_YearTest() {
		baseURI = "https://api.jolpi.ca/ergast";
		
		Response response = given().log().all()
				.when().log().all()
					.get("/f1/2022/circuits.json");

		// The response we have fetched is in JSON format, and we need to convert it into String format using the asString() method.
		// Why? We convert the response into a String using asString() because Jayway JSONPath's JsonPath.read() method can read JSON data from a String.
		String jsonResponse = response.asString();
		System.out.println("JSON Response: \n" + jsonResponse);
		
		// Automating the queries using JSONPath
		List<String> countryList = JsonPath.read(jsonResponse, "$..Circuits..country"); // use com.jway.jsonpath
		// read() method returns an Object, and we have to decide what type of object should be returned in our Java code.
		// How can we decide? The return type of "$..Circuits..country" is an ArrayList in the JSONPath Online Evaluator tool. Considering that, we will decide
		// to return a List in our Java code.
		System.out.println("Total number of the countries in the List: " + countryList.size());
		System.out.println(countryList);
		// or you can loop through it for vertical print.
		for(String e : countryList) {
			System.out.println(e);
		}
		
        // JSONPath Validations
        Assert.assertFalse(countryList.isEmpty(), "Country list should not be empty");
        Assert.assertTrue(countryList.contains("USA"), "USA should exist in the country list");
        Assert.assertTrue(countryList.contains("Japan"),"Japan should exist in the country list");
		
		System.out.println("--------- Fetching Circuits Quantity -----------");
		int totalCircuits = JsonPath.read(jsonResponse, "$.MRData.CircuitTable.Circuits.length()");
		System.out.println("Total number of Circuits: " + totalCircuits);
		
        // Verify circuit count
        Assert.assertTrue(totalCircuits > 0, "Circuit count should be greater than zero");
        Assert.assertTrue(totalCircuits == 22, "Expected circuit count to be 20, but found: " + totalCircuits);
        Assert.assertEquals(totalCircuits, countryList.size(), "Circuit count and country count should match");
	}
}
