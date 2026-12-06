package product_api;

import static io.restassured.RestAssured.given;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.jayway.jsonpath.JsonPath;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ProductAPITest {

	@Test
	public void getProducts_Print() {
		RestAssured.baseURI = "https://fakestoreapi.com";
		
		Response response = given().log().all()
				.when().log().all()
				.get("/products");
		
		String jsonResponse = response.asString();
		System.out.println("JSON Response: \n" + jsonResponse);
		
		List<Float> rateLessThanThree = JsonPath.read(jsonResponse, "$[?(@['rating']['rate'] < 3)]['rating']['rate']");
		// read() method returns an Object -- in Evaluator tool it is an ArrayList --> Return List<Float> in Java Code. (Small number so we used Float)
		System.out.println("Rates lower than 3: \n" + rateLessThanThree);
		Assert.assertFalse(rateLessThanThree.isEmpty(), "No product rates lower than 3 were found");
		Assert.assertTrue(rateLessThanThree.size() > 0, "Expected product rates lower than 3");
		
		// Fetching price for product ID = 3
		List<Float> product3Price = JsonPath.read(jsonResponse, "$[?(@.id==3)].price");
		// read() method returns an Object -- in Evaluator tool it is an ArrayList containing one value. Therefore, we return a List in Java code.
		System.out.println("Product 3 price: " + product3Price);
		Assert.assertFalse(product3Price.isEmpty(), "Product ID 3 price was not found");
		Assert.assertTrue(product3Price.size() > 0, "Expected price for product ID 3");
		
		// Fetching the Titles and Prices of the product where the "category = jewelery" 
		List<Object> jeweleryList = JsonPath.read(jsonResponse, "$[?(@.category == 'jewelery')]['title', 'price']");
		System.out.println("Fetching the titles and prices of the products where category = jewelery:");
		// read() method returns an Object -- in Evaluator tool it is an ArrayList containing different data types (String and numeric values) --> So we should return 
		// the data in the form List<Object> in Java Code.
		
		
		// We can also store the extracted data in a Map because the data looks like key-value pairs.
		// For the value, we will use "Object" as the data type in the Map generic because the values contain both Integer and floating-point numbers.
		// We cannot use a specific numeric data type because the extracted values have different data types. If we choose Integer, it will not accommodate floating-point values, 
		// and if we choose Float, it will append .0 to integer values.
		List<Map<String, Object>> jewelleryList = JsonPath.read(jsonResponse, "$[?(@.category == 'jewelery')]['title', 'price']");
		System.out.println("Fetching the titles and prices of the product where category = jewelery: \n" + jewelleryList);
		
		// To see the result in nice vertical format
		for (Map<String, Object> product : jewelleryList) {
		    System.out.println("----------------------------------------");
		    System.out.println("Product Title : " + product.get("title"));
		    System.out.println("Product Price : " + product.get("price"));
		}
		Assert.assertFalse(jeweleryList.isEmpty(), "No jewellery products were found");
		Assert.assertTrue(jeweleryList.size() > 0, "Expected jewellery products");
		
		System.out.println();
		// Fetching the titles and categories of the products where category = jewelery and rating.rate is between 2 and 4.
		List<Map<String, String>> jewelleryList2 = JsonPath.read(jsonResponse, "$[?(@.category == 'jewelery' && @.rating.rate >= 2 && @.rating.rate <= 4)]['title', 'category']");
		// We can store the extracted data in a List of Maps because the data looks like key-value pairs. We will use String as the key data type and String as the value data type.
		for (Map<String, String> product : jewelleryList2) {
		    System.out.println("----------------------------------------");
		    System.out.println("Product Title    : " + product.get("title"));
		    System.out.println("Product Category : " + product.get("category"));
		}
		Assert.assertFalse(jewelleryList2.isEmpty(), "No jewellery products found with rating between 2 and 4");
		Assert.assertTrue(jewelleryList2.size() > 0, "Expected jewellery products with ratings between 2 and 4");
		
		// Fetching Three properties: Extract the Titles, Prices and IDs of the product where the "category = jewelery" 
		List<Map<String, Object>> jewelleryList_3Properties = JsonPath.read(jsonResponse, "$[?(@.category == 'jewelery')]['title', 'price', 'id']");
		System.out.println("Fetching the titles, prices and IDs of the product where category = jewelery: \n" + jewelleryList_3Properties);
		
		// To see the result in nice vertical format
		for (Map<String, Object> product : jewelleryList_3Properties) {
		    System.out.println("----------------------------------------");
		    System.out.println("Product Title : " + product.get("title"));
		    System.out.println("Product Price : " + product.get("price"));
		    System.out.println("Product ID : " + product.get("id"));
		}
		Assert.assertFalse(jewelleryList_3Properties.isEmpty(), "Jewellery product details should not be empty");
		Assert.assertTrue(jewelleryList_3Properties.size() > 0, "Expected jewellery products with title, price, and ID");
		
		// Fetching the Title, Price, Image and Count of the second object in the json array
		Map<String, Object> productDetails = JsonPath.read(jsonResponse, "$[1]");
		System.out.println("Product Title : " + productDetails.get("title"));
		System.out.println("Product Price : " + productDetails.get("price"));
		System.out.println("Product Image : " + productDetails.get("image"));
		// Fetching count from the nested rating object.
		Map<String, Object> ratingDetails = (Map<String, Object>) productDetails.get("rating");
		System.out.println("Product Count : " + ratingDetails.get("count"));
		
		Assert.assertNotNull(productDetails.get("title"), "Product title should not be null");
		Assert.assertNotNull(ratingDetails.get("count"), "Product count should not be null");
		
	}

}
